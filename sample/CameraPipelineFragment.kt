package com.effectssdk.tsvb.demo.fragment

import android.content.Context
import android.graphics.Bitmap
import android.os.Bundle
import android.util.Log
import android.util.Size
import android.view.LayoutInflater
import android.view.SurfaceHolder
import android.view.SurfaceView
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.effectssdk.tsvb.AuthStatus
import com.effectssdk.tsvb.Camera
import com.effectssdk.tsvb.SDKFactory
import com.effectssdk.tsvb.pipeline.CameraPipeline
import com.effectssdk.tsvb.pipeline.ColorCorrectionConfig
import com.effectssdk.tsvb.pipeline.PipelineError
import com.effectssdk.tsvb.pipeline.PortraitLightingOptions
import com.effectssdk.tsvb.pipeline.SegmentationMode
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/** Obtain CAMERA permission before opening this fragment. */
class CameraPipelineFragment : Fragment() {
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
                    Log.e("CameraSample", "Session failed", error)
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
                Log.e("CameraSample", "Authorization failed ($status)")
                return
            }

            startCameraPreview(factory, context, preview)
        } finally {
            factory.release()
        }
    }

    // Prepare the model on a worker thread. Only the UI and CameraX binding need the main thread.
    private suspend fun startCameraPreview(factory: SDKFactory, context: Context, preview: SurfaceView) {
        val pipeline = factory.createCameraPipeline(
            context = context,
            camera = Camera.FRONT,
            resolution = Size(1280, 720)
        )
        try {
            val blur = pipeline.enableBlurBackground(0.75f)
            if (blur != PipelineError.OK) {
                Log.e("CameraSample", "Cannot enable blur ($blur)")
                return
            }
            configureEffects(pipeline)
            pipeline.setFPSListener { fps -> Log.d("CameraSample", "FPS $fps") }
            pipeline.setOrientationChangeListener { orientation, rotation ->
                Log.d("CameraSample", "$orientation, rotation $rotation")
            }

            withContext(Dispatchers.Main) {
                showPreview(preview, pipeline)
            }
        } finally {
            pipeline.release()
        }
    }

    private suspend fun showPreview(preview: SurfaceView, pipeline: CameraPipeline) {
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
            pipeline.startPipeline()
            awaitCancellation()
        } finally {
            pipeline.stopPipeline()
            holder.removeCallback(callback)
            pipeline.setOutputSurface(null)
        }
    }

    // Optional effects. Keep only the ones you need.
    private fun configureEffects(pipeline: CameraPipeline) {
        pipeline.setSegmentationMode(SegmentationMode.AUTO)

        if (pipeline.enableBeautification() == PipelineError.OK) {
            pipeline.setBeautificationLevel(0.5f)
        }

        if (pipeline.enablePortraitLighting() == PipelineError.OK) {
            val options = PortraitLightingOptions(lightStrength = 0.6f, backgroundDarkness = 0.4f)
            pipeline.setPortraitLightingOptions(options)
        }

        val noise = pipeline.enableNoiseSuppression()
        if (noise != PipelineError.OK) Log.w("CameraSample", "Noise suppression unavailable ($noise)")

        if (pipeline.enableSharpening() == PipelineError.OK) {
            pipeline.setSharpeningPower(0.4f)
        }

        if (pipeline.enableColorCorrection() == PipelineError.OK) {
            val config = ColorCorrectionConfig(autoMode = true, power = 1f, updatePeriodMs = 200f)
            pipeline.setColorCorrectionConfig(config)
        }
    }

    // Call these examples from configureEffects as needed.
    private fun replaceBackground(pipeline: CameraPipeline, background: Bitmap?) {
        pipeline.setBackground(background) // null makes the background transparent.
        if (pipeline.enableReplaceBackground() == PipelineError.OK) {
            pipeline.disableBlurBackground()
        }
    }

    private fun autoFrame(pipeline: CameraPipeline) {
        if (pipeline.enableSmartZoom() == PipelineError.OK) {
            pipeline.setSmartZoomLevel(0.4f)
        }
    }

    private fun brightenDarkScenes(pipeline: CameraPipeline) {
        if (pipeline.enableLowLightAdjustment() == PipelineError.OK) {
            pipeline.setLowLightAdjustmentPower(0.8f)
        }
    }

    // Choose one of these alternatives to automatic color correction.
    private fun matchColors(pipeline: CameraPipeline, reference: Bitmap) {
        if (pipeline.enableColorCorrectionWithReference(reference) == PipelineError.OK) {
            pipeline.setColorCorrectionPower(1f)
        }
    }

    private fun applyLut(pipeline: CameraPipeline, cubeData: ByteArray) {
        if (pipeline.enableColorCorrectionWithLutData(cubeData) == PipelineError.OK) {
            pipeline.setColorCorrectionPower(1f)
        }
    }
}
