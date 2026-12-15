//[tsvb](../../../index.md)/[com.effectssdk.tsvb.pipeline](../index.md)/[BasePipeline](index.md)/[enableColorCorrection](enable-color-correction.md)

# enableColorCorrection

[androidJvm]\
abstract fun [enableColorCorrection](enable-color-correction.md)(): [PipelineError](../-pipeline-error/index.md)

Enable automatic color correction: white balance, exposure and local contrast, driven by an analysis of the frame. Options see in [setColorCorrectionConfig](set-color-correction-config.md).

The color correction effects - this one, [enableColorCorrectionWithReference](enable-color-correction-with-reference.md), [enableColorCorrectionWithLutFile](enable-color-correction-with-lut-file.md) and [enableColorCorrectionWithLutData](enable-color-correction-with-lut-data.md) - are mutually exclusive: enabling one disables the other.

#### Return

[PipelineError.OK](../-pipeline-error/-o-k/index.md), or why the effect is not enabled.