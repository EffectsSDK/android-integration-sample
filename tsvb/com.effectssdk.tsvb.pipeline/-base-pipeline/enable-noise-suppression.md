//[tsvb](../../../index.md)/[com.effectssdk.tsvb.pipeline](../index.md)/[BasePipeline](index.md)/[enableNoiseSuppression](enable-noise-suppression.md)

# enableNoiseSuppression

[androidJvm]\
abstract fun [enableNoiseSuppression](enable-noise-suppression.md)(): [PipelineError](../-pipeline-error/index.md)

Enable noise suppression: freezes sensor noise, weaker where the scene moves. Works together with any other effect.

#### Return

[PipelineError.OK](../-pipeline-error/-o-k/index.md), or why the effect is not enabled.