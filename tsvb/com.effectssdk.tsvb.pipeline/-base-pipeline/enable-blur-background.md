//[tsvb](../../../index.md)/[com.effectssdk.tsvb.pipeline](../index.md)/[BasePipeline](index.md)/[enableBlurBackground](enable-blur-background.md)

# enableBlurBackground

[androidJvm]\
abstract fun [enableBlurBackground](enable-blur-background.md)(power: [Float](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-float/index.html)): [PipelineError](../-pipeline-error/index.md)

Enable background blur, or change its power if it is enabled.

Independent of [enableReplaceBackground](enable-replace-background.md): with both enabled the custom background is blurred too.

#### Return

[PipelineError.OK](../-pipeline-error/-o-k/index.md), or why the effect is not enabled.

#### Parameters

androidJvm

| | |
|---|---|
| power | -     blur power, clamped into 0..1; a non-finite value is ignored. A higher value reduces performance. |