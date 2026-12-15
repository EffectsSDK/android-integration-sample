//[tsvb](../../../index.md)/[com.effectssdk.tsvb.pipeline](../index.md)/[BasePipeline](index.md)/[enablePortraitLighting](enable-portrait-lighting.md)

# enablePortraitLighting

[androidJvm]\
abstract fun [enablePortraitLighting](enable-portrait-lighting.md)(): [PipelineError](../-pipeline-error/index.md)

Enable portrait lighting.

Brightens the person and dims the background around them, as if a light were aimed at the subject. Needs segmentation, so it works on top of any background effects, including none. See [setPortraitLightingOptions](set-portrait-lighting-options.md).

#### Return

[PipelineError.OK](../-pipeline-error/-o-k/index.md), or why the effect is not enabled.

[androidJvm]\
open fun [~~enablePortraitLighting~~](enable-portrait-lighting.md)(enable: [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html)): [Any](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-any/index.html)

---

### Deprecated

Use enablePortraitLighting() and disablePortraitLighting().

#### Replace with

```kotlin
if (enable) enablePortraitLighting() else disablePortraitLighting()
```
---

Enable\disable portrait lighting.

#### Parameters

androidJvm

| | |
|---|---|
| enable | -     set true if portrait lighting is required. |