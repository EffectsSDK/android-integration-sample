//[tsvb](../../../index.md)/[com.effectssdk.tsvb.pipeline](../index.md)/[BasePipeline](index.md)/[setColorCorrectionPeriod](set-color-correction-period.md)

# setColorCorrectionPeriod

[androidJvm]\
open fun [setColorCorrectionPeriod](set-color-correction-period.md)(periodMs: [Float](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-float/index.html))

Set time between two analyses of the frame by the color corrector.

Shorthand for [setColorCorrectionConfig](set-color-correction-config.md) with only the period changed.

#### Parameters

androidJvm

| | |
|---|---|
| periodMs | -     milliseconds between analyses, clamped into 0..5000; a non-finite value is ignored |