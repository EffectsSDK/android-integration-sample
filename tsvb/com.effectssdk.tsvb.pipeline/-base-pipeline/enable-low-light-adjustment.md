//[tsvb](../../../index.md)/[com.effectssdk.tsvb.pipeline](../index.md)/[BasePipeline](index.md)/[enableLowLightAdjustment](enable-low-light-adjustment.md)

# enableLowLightAdjustment

[androidJvm]\
abstract fun [enableLowLightAdjustment](enable-low-light-adjustment.md)(): [PipelineError](../-pipeline-error/index.md)

Enable low light adjustment: brightens a dark video, the exposure follows the scene. Works together with any other effect; recommended together with [enableColorCorrection](enable-color-correction.md).

#### Return

[PipelineError.OK](../-pipeline-error/-o-k/index.md), or why the effect is not enabled.

[androidJvm]\
open fun [~~enableLowLightAdjustment~~](enable-low-light-adjustment.md)(enable: [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html)): [Any](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-any/index.html)

---

### Deprecated

Use enableLowLightAdjustment() and disableLowLightAdjustment().

#### Replace with

```kotlin
if (enable) enableLowLightAdjustment() else disableLowLightAdjustment()
```
---

Enable\disable low light adjustment.

#### Parameters

androidJvm

| | |
|---|---|
| enable | -     set true if low light adjustment is required. |