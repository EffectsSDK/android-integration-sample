//[tsvb](../../../index.md)/[com.effectssdk.tsvb.pipeline](../index.md)/[BasePipeline](index.md)/[enableSharpening](enable-sharpening.md)

# enableSharpening

[androidJvm]\
abstract fun [enableSharpening](enable-sharpening.md)(): [PipelineError](../-pipeline-error/index.md)

Enable sharpening: makes frame details more distinct. The strength of the effect is set by [setSharpeningPower](set-sharpening-power.md).

#### Return

[PipelineError.OK](../-pipeline-error/-o-k/index.md), or why the effect is not enabled.

[androidJvm]\
open fun [~~enableSharpening~~](enable-sharpening.md)(sharpnessEnabled: [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html)): [Any](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-any/index.html)

---

### Deprecated

Use enableSharpening() and disableSharpening().

#### Replace with

```kotlin
if (sharpnessEnabled) enableSharpening() else disableSharpening()
```
---

Enable\disable sharpening option.

#### Parameters

androidJvm

| | |
|---|---|
| sharpnessEnabled | -     set true if sharpening option required. |