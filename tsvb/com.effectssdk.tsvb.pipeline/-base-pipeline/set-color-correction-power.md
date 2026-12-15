//[tsvb](../../../index.md)/[com.effectssdk.tsvb.pipeline](../index.md)/[BasePipeline](index.md)/[setColorCorrectionPower](set-color-correction-power.md)

# setColorCorrectionPower

[androidJvm]\
open fun [setColorCorrectionPower](set-color-correction-power.md)(power: [Float](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-float/index.html))

Set power of the color correction effects.

Shorthand for [setColorCorrectionConfig](set-color-correction-config.md) with only the power changed. It drives every effect [enableColorCorrection](enable-color-correction.md) and the methods next to it enable: the strength of the automatic correction, and how much of the color grading or the LUT is applied.

#### Parameters

androidJvm

| | |
|---|---|
| power | -     correction strength, clamped into 0..1; a non-finite value is ignored |