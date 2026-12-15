//[tsvb](../../../index.md)/[com.effectssdk.tsvb.pipeline](../index.md)/[BasePipeline](index.md)/[enableColorCorrectionWithLutData](enable-color-correction-with-lut-data.md)

# enableColorCorrectionWithLutData

[androidJvm]\
abstract fun [enableColorCorrectionWithLutData](enable-color-correction-with-lut-data.md)(cubeData: [ByteArray](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-byte-array/index.html)): [PipelineError](../-pipeline-error/index.md)

Enable color filtering by a 3D lookup table (LUT), the contents of a .cube file: an asset of the application, say. Disables another color correction effect, see [enableColorCorrection](enable-color-correction.md).

#### Return

[PipelineError.OK](../-pipeline-error/-o-k/index.md), or why the effect is not enabled.

#### Parameters

androidJvm

| | |
|---|---|
| cubeData | -     the contents of the .cube file. LUTs of size up to 65 are supported. |