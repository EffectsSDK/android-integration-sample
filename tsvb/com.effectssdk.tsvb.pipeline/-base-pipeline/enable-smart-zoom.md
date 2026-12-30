//[tsvb](../../../index.md)/[com.effectssdk.tsvb.pipeline](../index.md)/[BasePipeline](index.md)/[enableSmartZoom](enable-smart-zoom.md)

# enableSmartZoom

[androidJvm]\
abstract fun [enableSmartZoom](enable-smart-zoom.md)(): [PipelineError](../-pipeline-error/index.md)

Enable smart zoom: the frame is cropped around the face, so that the face fills the share of the frame [setSmartZoomLevel](set-smart-zoom-level.md) sets.

#### Return

[PipelineError.OK](../-pipeline-error/-o-k/index.md), or why the effect is not enabled.