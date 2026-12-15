//[tsvb](../../../index.md)/[com.effectssdk.tsvb.pipeline](../index.md)/[BasePipeline](index.md)/[setLowLightConfig](set-low-light-config.md)

# setLowLightConfig

[androidJvm]\
open fun [~~setLowLightConfig~~](set-low-light-config.md)(config: [LowLightConfig](../-low-light-config/index.md))

---

### Deprecated

Use setLowLightAdjustmentPower().

#### Replace with

```kotlin
setLowLightAdjustmentPower(config.power)
```
---

Set low light effect config.

Options see in [LowLightConfig](../-low-light-config/index.md).

Works only if color correction is set to [ColorCorrectionMode.LOW_LIGHT_MODE](../-color-correction-mode/-l-o-w_-l-i-g-h-t_-m-o-d-e/index.md). See [setColorCorrectionMode](set-color-correction-mode.md).

#### Parameters

androidJvm

| | |
|---|---|
| config | -     low light config |