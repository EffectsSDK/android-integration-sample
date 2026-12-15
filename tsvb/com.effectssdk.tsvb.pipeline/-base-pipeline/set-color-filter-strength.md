//[tsvb](../../../index.md)/[com.effectssdk.tsvb.pipeline](../index.md)/[BasePipeline](index.md)/[setColorFilterStrength](set-color-filter-strength.md)

# setColorFilterStrength

[androidJvm]\
open fun [~~setColorFilterStrength~~](set-color-filter-strength.md)(strength: [Float](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-float/index.html))

---

### Deprecated

Use setColorCorrectionPower().

#### Replace with

```kotlin
setColorCorrectionPower(strength)
```
---

Set color filter strength.

Works only if color correction options enabled. See [setColorCorrectionMode](set-color-correction-mode.md).

#### Parameters

androidJvm

| | |
|---|---|
| strength | -     filter strength. Must be in 0..1 |