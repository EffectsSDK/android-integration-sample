//[tsvb](../../../index.md)/[com.effectssdk.tsvb.pipeline](../index.md)/[BasePipeline](index.md)/[enableReplaceBackground](enable-replace-background.md)

# enableReplaceBackground

[androidJvm]\
abstract fun [enableReplaceBackground](enable-replace-background.md)(): [PipelineError](../-pipeline-error/index.md)

Enable background replacement.

The background is the image of [setBackground](set-background.md), transparent while there is none. If background blur is enabled, the image is blurred too.

#### Return

[PipelineError.OK](../-pipeline-error/-o-k/index.md), or why the effect is not enabled.