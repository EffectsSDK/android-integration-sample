package com.effectssdk.tsvb.demo.fragment

import android.content.Context
import android.content.res.Configuration
import android.media.MediaRecorder
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.util.Size
import android.view.LayoutInflater
import android.view.Surface
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.effectssdk.tsvb.AuthStatus
import com.effectssdk.tsvb.Camera
import com.effectssdk.tsvb.SDKFactory
import com.effectssdk.tsvb.pipeline.CameraPipeline
import com.effectssdk.tsvb.pipeline.PipelineError
import java.io.File
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/** Obtain CAMERA and RECORD_AUDIO permission before opening this fragment. */
class VideoRecordFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        val button = Button(inflater.context)
        button.text = "Start recording"
        button.isEnabled = false
        return button
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val button = view as Button
        val context = requireContext().applicationContext
        val owner = viewLifecycleOwner

        // Start a new session when visible. Leaving the screen runs the finally blocks below.
        owner.lifecycleScope.launch(Dispatchers.Default) {
            owner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                try {
                    runSession(context, button)
                } catch (error: Exception) {
                    if (error is CancellationException) throw error
                    Log.e("VideoSample", "Session failed", error)
                }
            }
        }
    }

    private suspend fun runSession(context: Context, button: Button) {
        val factory = SDKFactory.create(context)
        try {
            // Wait for the asynchronous authorization result before creating the pipeline.
            val authorization = CompletableDeferred<AuthStatus>()
            factory.auth("YOUR_CUSTOMER_ID") { result ->
                authorization.complete(result.status)
            }
            val status = authorization.await()
            if (status != AuthStatus.ACTIVE) {
                Log.e("VideoSample", "Authorization failed ($status)")
                return
            }

            recordVideo(factory, context, button)
        } finally {
            factory.release()
        }
    }

    // Prepare the model on a worker thread. Only the UI and CameraX binding need the main thread.
    private suspend fun recordVideo(factory: SDKFactory, context: Context, button: Button) {
        val pipeline = factory.createCameraPipeline(
            context = context,
            camera = Camera.FRONT,
            resolution = Size(1280, 720)
        )
        try {
            val blur = pipeline.enableBlurBackground(0.75f)
            if (blur != PipelineError.OK) {
                Log.e("VideoSample", "Cannot enable blur ($blur)")
                return
            }

            withContext(Dispatchers.Main) {
                handleRecording(button, pipeline)
            }
        } finally {
            pipeline.release()
        }
    }

    private suspend fun handleRecording(button: Button, pipeline: CameraPipeline) {
        var recording: Recording? = null
        button.isEnabled = true
        button.setOnClickListener {
            val active = recording
            if (active == null) {
                try {
                    recording = startRecording(button.context, pipeline)
                    button.text = "Stop recording"
                } catch (e: Exception) {
                    Log.e("VideoSample", "Could not start recording", e)
                }
            } else {
                active.stop(pipeline)
                recording = null
                button.text = "Start recording"
            }
        }
        try {
            awaitCancellation()
        } finally {
            button.setOnClickListener(null)
            button.isEnabled = false
            button.text = "Start recording"
            recording?.stop(pipeline)
        }
    }

    @Suppress("DEPRECATION") // The context constructor requires API 31.
    private fun startRecording(context: Context, pipeline: CameraPipeline): Recording {
        val file = File.createTempFile("effects-", ".mp4", context.filesDir)
        val recorder = if (Build.VERSION.SDK_INT >= 31) MediaRecorder(context) else MediaRecorder()
        try {
            recorder.setAudioSource(MediaRecorder.AudioSource.MIC)
            recorder.setVideoSource(MediaRecorder.VideoSource.SURFACE)
            recorder.setOutputFormat(MediaRecorder.OutputFormat.MPEG_4)
            recorder.setOutputFile(file.absolutePath)
            recorder.setVideoEncoder(MediaRecorder.VideoEncoder.H264)
            recorder.setAudioEncoder(MediaRecorder.AudioEncoder.AAC)
            recorder.setVideoEncodingBitRate(6_000_000)
            recorder.setVideoFrameRate(30)
            if (resources.configuration.orientation == Configuration.ORIENTATION_LANDSCAPE) {
                recorder.setVideoSize(1280, 720)
            } else {
                recorder.setVideoSize(720, 1280)
            }
            recorder.prepare()
            val surface = recorder.surface
            try {
                recorder.start()
                pipeline.setOutputSurface(surface)
                pipeline.startPipeline()
                return Recording(recorder, surface, file)
            } catch (e: Exception) {
                surface.release()
                throw e
            }
        } catch (e: Exception) {
            recorder.release()
            file.delete()
            throw e
        }
    }

    private class Recording(
        val recorder: MediaRecorder,
        val surface: Surface,
        val file: File,
    ) {
        fun stop(pipeline: CameraPipeline) {
            pipeline.stopPipeline()
            pipeline.setOutputSurface(null)
            try {
                recorder.stop()
                Log.i("VideoSample", "Saved ${file.absolutePath}")
            } catch (e: RuntimeException) {
                // Stopping before the first encoded frame can leave an invalid MP4.
                file.delete()
                Log.e("VideoSample", "Recording failed", e)
            } finally {
                surface.release()
                recorder.release()
            }
        }
    }
}
