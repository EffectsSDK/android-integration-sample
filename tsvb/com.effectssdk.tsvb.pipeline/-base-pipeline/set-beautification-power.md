//[tsvb](../../../index.md)/[com.effectssdk.tsvb.pipeline](../index.md)/[BasePipeline](index.md)/[setBeautificationPower](set-beautification-power.md)

# setBeautificationPower

[androidJvm]\
open fun [~~setBeautificationPower~~](set-beautification-power.md)(power: [Float](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-float/index.html))

---

### Deprecated

Use setBeautificationLevel().

#### Replace with

```kotlin
setBeautificationLevel(power)
```
---

Set power for beautification filter. The strength of the effect: 0 leaves the frame untouched, 1 is the maximum smoothing.

#### Parameters

androidJvm

| | |
|---|---|
| power | -     filter power. [power](set-beautification-power.md) must be in 0..1 |