//[tsvb](../../../index.md)/[com.effectssdk.tsvb.pipeline](../index.md)/[ColorCorrectionConfig](index.md)

# ColorCorrectionConfig

[androidJvm]\
data class [ColorCorrectionConfig](index.md)(val autoMode: [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html) = true, val power: [Float](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-float/index.html) = 1.0f, val whiteBalance: [Float](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-float/index.html) = 0.0f, val exposure: [Float](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-float/index.html) = 0.0f, val temperature: [Float](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-float/index.html) = 0.0f, val tint: [Float](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-float/index.html) = 0.0f, val vibrance: [Float](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-float/index.html) = 0.0f, val contrast: [Float](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-float/index.html) = 0.0f, val updatePeriodMs: [Float](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-float/index.html) = 200.0f)

Configuration for the color correction effect.

Works only if color correction is enabled, see [BasePipeline.enableColorCorrection](../-base-pipeline/enable-color-correction.md). [power](power.md) also drives color grading and LUT filtering.

Every field is applied on each call: the ones you do not pass take the defaults declared here. To change one field and keep the rest, use copy on the value returned by [BasePipeline.getColorCorrectionConfig](../-base-pipeline/get-color-correction-config.md).

## Constructors

| | |
|---|---|
| [ColorCorrectionConfig](-color-correction-config.md) | [androidJvm]<br>constructor(autoMode: [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html) = true, power: [Float](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-float/index.html) = 1.0f, whiteBalance: [Float](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-float/index.html) = 0.0f, exposure: [Float](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-float/index.html) = 0.0f, temperature: [Float](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-float/index.html) = 0.0f, tint: [Float](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-float/index.html) = 0.0f, vibrance: [Float](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-float/index.html) = 0.0f, contrast: [Float](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-float/index.html) = 0.0f, updatePeriodMs: [Float](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-float/index.html) = 200.0f) |

## Properties

| Name | Summary |
|---|---|
| [autoMode](auto-mode.md) | [androidJvm]<br>val [autoMode](auto-mode.md): [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html) |
| [contrast](contrast.md) | [androidJvm]<br>val [contrast](contrast.md): [Float](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-float/index.html) |
| [exposure](exposure.md) | [androidJvm]<br>val [exposure](exposure.md): [Float](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-float/index.html) |
| [power](power.md) | [androidJvm]<br>val [power](power.md): [Float](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-float/index.html) |
| [temperature](temperature.md) | [androidJvm]<br>val [temperature](temperature.md): [Float](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-float/index.html) |
| [tint](tint.md) | [androidJvm]<br>val [tint](tint.md): [Float](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-float/index.html) |
| [updatePeriodMs](update-period-ms.md) | [androidJvm]<br>val [updatePeriodMs](update-period-ms.md): [Float](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-float/index.html) |
| [vibrance](vibrance.md) | [androidJvm]<br>val [vibrance](vibrance.md): [Float](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-float/index.html) |
| [whiteBalance](white-balance.md) | [androidJvm]<br>val [whiteBalance](white-balance.md): [Float](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-float/index.html) |