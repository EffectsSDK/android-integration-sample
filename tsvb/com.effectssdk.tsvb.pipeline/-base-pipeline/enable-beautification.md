//[tsvb](../../../index.md)/[com.effectssdk.tsvb.pipeline](../index.md)/[BasePipeline](index.md)/[enableBeautification](enable-beautification.md)

# enableBeautification

[androidJvm]\
abstract fun [enableBeautification](enable-beautification.md)(): [PipelineError](../-pipeline-error/index.md)

Enable beautification: hides skin defects. Its level is set by [setBeautificationLevel](set-beautification-level.md).

#### Return

[PipelineError.OK](../-pipeline-error/-o-k/index.md), or why the effect is not enabled.

[androidJvm]\
open fun [~~enableBeautification~~](enable-beautification.md)(enable: [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html)): [Any](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-any/index.html)

---

### Deprecated

Use enableBeautification() and disableBeautification().

#### Replace with

```kotlin
if (enable) enableBeautification() else disableBeautification()
```
---

Enable\disable beautification mode.

This option allow to hide skin defects.

#### Parameters

androidJvm

| | |
|---|---|
| enable | -     set true if beautification option required. |