//[tsvb](../../../index.md)/[com.effectssdk.tsvb.pipeline](../index.md)/[BasePipeline](index.md)/[enableNoiseSuppression](enable-noise-suppression.md)

# enableNoiseSuppression

[androidJvm]\
abstract fun [enableNoiseSuppression](enable-noise-suppression.md)(): [PipelineError](../-pipeline-error/index.md)

Enable noise suppression: freezes sensor noise, weaker where the scene moves. Works together with any other effect.

#### Return

[PipelineError.OK](../-pipeline-error/-o-k/index.md), or why the effect is not enabled.

[androidJvm]\
open fun [~~enableNoiseSuppression~~](enable-noise-suppression.md)(enable: [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html)): [Any](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-any/index.html)

---

### Deprecated

Use enableNoiseSuppression() and disableNoiseSuppression().

#### Replace with

```kotlin
if (enable) enableNoiseSuppression() else disableNoiseSuppression()
```
---

Enable\disable noise suppression.

#### Parameters

androidJvm

| | |
|---|---|
| enable | -     set true if noise suppression is required. |