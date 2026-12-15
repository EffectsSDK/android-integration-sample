//[tsvb](../../../index.md)/[com.effectssdk.tsvb.pipeline](../index.md)/[BasePipeline](index.md)/[setLowLightPower](set-low-light-power.md)

# setLowLightPower

[androidJvm]\
open fun [~~setLowLightPower~~](set-low-light-power.md)(power: [Float](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-float/index.html))

---

### Deprecated

Use setLowLightAdjustmentPower().

#### Replace with

```kotlin
setLowLightAdjustmentPower(power)
```
---

Set low light effect power.

Shorthand for [setLowLightConfig](set-low-light-config.md) with only the power changed.

#### Parameters

androidJvm

| | |
|---|---|
| power | -     effect strength. Must be in 0..1 |