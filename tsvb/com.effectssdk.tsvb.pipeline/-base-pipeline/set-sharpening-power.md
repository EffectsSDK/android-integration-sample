//[tsvb](../../../index.md)/[com.effectssdk.tsvb.pipeline](../index.md)/[BasePipeline](index.md)/[setSharpeningPower](set-sharpening-power.md)

# setSharpeningPower

[androidJvm]\
abstract fun [setSharpeningPower](set-sharpening-power.md)(power: [Float](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-float/index.html))

Set the power of sharpening, higher is sharper. Kept while sharpening is disabled.

#### Parameters

androidJvm

| | |
|---|---|
| power | -     sharpening power, clamped into 0..1; a non-finite value is ignored. Default 0.3. |