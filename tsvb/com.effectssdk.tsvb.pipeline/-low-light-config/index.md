//[tsvb](../../../index.md)/[com.effectssdk.tsvb.pipeline](../index.md)/[LowLightConfig](index.md)

# LowLightConfig

[androidJvm]\
data class [~~LowLightConfig~~](index.md)(val power: [Float](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-float/index.html) = 0.8f)---

### Deprecated

Use BasePipeline.setLowLightAdjustmentPower().

---

Configuration for the low light effect.

Works only if color correction is set to [ColorCorrectionMode.LOW_LIGHT_MODE](../-color-correction-mode/-l-o-w_-l-i-g-h-t_-m-o-d-e/index.md). See [BasePipeline.setColorCorrectionMode](../-base-pipeline/set-color-correction-mode.md).

Only the fields you pass are changed, the rest keep their current values: use named arguments or copy.

## Constructors

| | |
|---|---|
| [LowLightConfig](-low-light-config.md) | [androidJvm]<br>constructor(power: [Float](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-float/index.html) = 0.8f) |

## Properties

| Name | Summary |
|---|---|
| [power](power.md) | [androidJvm]<br>val [power](power.md): [Float](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-float/index.html) = 0.8f |