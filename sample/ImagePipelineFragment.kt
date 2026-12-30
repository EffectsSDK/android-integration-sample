package com.effectssdk.tsvb.demo.fragment

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Matrix
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.SurfaceHolder
import android.view.SurfaceView
import android.view.View
import android.view.ViewGroup
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.lifecycle.awaitInstance
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.effectssdk.tsvb.AuthStatus
import com.effectssdk.tsvb.SDKFactory
import com.effectssdk.tsvb.pipeline.ImagePipeline
import com.effectssdk.tsvb.pipeline.PipelineError
import java.util.concurrent.Executors
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/** Obtain CAMERA permission before opening this fragment. */
class ImagePipelineFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        return SurfaceView(inflater.context)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val preview = view as SurfaceView
        val context = requireContext().applicationContext
        val owner = viewLifecycleOwner

        // Start a new session when visible. Leaving the screen runs the finally blocks below.
        owner.lifecycleScope.launch(Dispatchers.Default) {
            owner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                try {
                    runSession(context, preview)
                } catch (error: Exception) {
                    if (error is CancellationException) throw error
                    Log.e("ImageSample", "Session failed", error)
                }
            }
        }
    }

    private suspend fun runSession(context: Context, preview: SurfaceView) {
        val factory = SDKFactory.create(context)
        try {
            // Wait for the asynchronous authorization result before creating the pipeline.
            val authorization = CompletableDeferred<AuthStatus>()
            factory.auth("YOUR_CUSTOMER_ID") { result ->
                authorization.complete(result.status)
            }
            val status = authorization.await()
            if (status != AuthStatus.ACTIVE) {
                Log.e("ImageSample", "Authorization failed ($status)")
                return
            }

            processCameraFrames(factory, context, preview)
        } finally {
            factory.release()
        }
    }

    // Prepare the model on a worker thread. Only the UI and CameraX binding need the main thread.
    private suspend fun processCameraFrames(factory: SDKFactory, context: Context, preview: SurfaceView) {
        val pipeline = factory.createImagePipeline(context)
        try {
            val blur = pipeline.enableBlurBackground(0.75f)
            if (blur != PipelineError.OK) {
                Log.e("ImageSample", "Cannot enable blur ($blur)")
                return
            }

            // Optional CPU output. Remove this listener if you only need the preview.
            pipeline.setOnFrameAvailableListener { bitmap, timestampUs ->
                Log.v("ImageSample", "Frame ${bitmap.width}x${bitmap.height} at $timestampUs us")
            }

            withContext(Dispatchers.Main) {
                showPreview(preview, pipeline)
            }
        } finally {
            pipeline.release()
        }
    }

    private suspend fun showPreview(preview: SurfaceView, pipeline: ImagePipeline) {
        val holder = preview.holder
        val callback = object : SurfaceHolder.Callback {
            override fun surfaceCreated(holder: SurfaceHolder) {
                pipeline.setOutputSurface(holder.surface)
            }

            override fun surfaceChanged(holder: SurfaceHolder, format: Int, width: Int, height: Int) = Unit

            override fun surfaceDestroyed(holder: SurfaceHolder) {
                pipeline.setOutputSurface(null)
            }
        }

        holder.addCallback(callback)
        try {
            // The surface may already exist when authorization finishes.
            if (holder.surface.isValid) pipeline.setOutputSurface(holder.surface)
            streamCameraFrames(pipeline)
        } finally {
            holder.removeCallback(callback)
            pipeline.setOutputSurface(null)
        }
    }

    private suspend fun streamCameraFrames(pipeline: ImagePipeline) {
        val provider = ProcessCameraProvider.awaitInstance(requireContext())
        val analysis = ImageAnalysis.Builder()
            .setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST)
            .build()
        val executor = Executors.newSingleThreadExecutor()
        try {
            analysis.setAnalyzer(executor) { image ->
                try {
                    val frame = uprightBitmap(image)
                    // CameraX timestamps are in nanoseconds. The SDK expects microseconds.
                    val timestampUs = image.imageInfo.timestamp / 1_000L
                    pipeline.process(frame, timestampUs)
                } finally {
                    image.close()
                }
            }
            provider.bindToLifecycle(viewLifecycleOwner, CameraSelector.DEFAULT_FRONT_CAMERA, analysis)
            awaitCancellation()
        } finally {
            analysis.clearAnalyzer()
            provider.unbind(analysis)
            executor.shutdown()
        }
    }

    private fun uprightBitmap(image: ImageProxy): Bitmap {
        val bitmap = image.toBitmap()
        val rotation = image.imageInfo.rotationDegrees
        if (rotation == 0) return bitmap

        val matrix = Matrix()
        matrix.setRotate(rotation.toFloat())
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.width, bitmap.height, matrix, true)
    }
}
