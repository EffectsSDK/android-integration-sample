//[tsvb](../../../index.md)/[com.effectssdk.tsvb.pipeline](../index.md)/[BasePipeline](index.md)/[enableColorCorrectionWithReference](enable-color-correction-with-reference.md)

# enableColorCorrectionWithReference

[androidJvm]\
abstract fun [enableColorCorrectionWithReference](enable-color-correction-with-reference.md)(reference: [Bitmap](https://developer.android.com/reference/kotlin/android/graphics/Bitmap.html)): [PipelineError](../-pipeline-error/index.md)

Enable color grading: the colors of the video are brought to those of [reference](enable-color-correction-with-reference.md). Disables another color correction effect, see [enableColorCorrection](enable-color-correction.md).

The grading is prepared in the background, it shows a few frames later.

#### Return

[PipelineError.OK](../-pipeline-error/-o-k/index.md), or why the effect is not enabled.

#### Parameters

androidJvm

| | |
|---|---|
| reference | -     the image to take the colors from |