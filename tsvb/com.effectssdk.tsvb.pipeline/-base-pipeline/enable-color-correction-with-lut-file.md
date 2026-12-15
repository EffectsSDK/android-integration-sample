//[tsvb](../../../index.md)/[com.effectssdk.tsvb.pipeline](../index.md)/[BasePipeline](index.md)/[enableColorCorrectionWithLutFile](enable-color-correction-with-lut-file.md)

# enableColorCorrectionWithLutFile

[androidJvm]\
abstract fun [enableColorCorrectionWithLutFile](enable-color-correction-with-lut-file.md)(path: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)): [PipelineError](../-pipeline-error/index.md)

Enable color filtering by a 3D lookup table (LUT) in a .cube file. Disables another color correction effect, see [enableColorCorrection](enable-color-correction.md).

#### Return

[PipelineError.OK](../-pipeline-error/-o-k/index.md), or why the effect is not enabled.

#### Parameters

androidJvm

| | |
|---|---|
| path | -     path to the .cube file. LUTs of size up to 65 are supported. |