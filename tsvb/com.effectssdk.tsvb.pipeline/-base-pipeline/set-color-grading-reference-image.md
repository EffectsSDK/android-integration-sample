//[tsvb](../../../index.md)/[com.effectssdk.tsvb.pipeline](../index.md)/[BasePipeline](index.md)/[setColorGradingReferenceImage](set-color-grading-reference-image.md)

# setColorGradingReferenceImage

[androidJvm]\
open fun [~~setColorGradingReferenceImage~~](set-color-grading-reference-image.md)(bitmap: [Bitmap](https://developer.android.com/reference/kotlin/android/graphics/Bitmap.html))

---

### Deprecated

Use enableColorCorrectionWithReference().

#### Replace with

```kotlin
enableColorCorrectionWithReference(bitmap)
```
---

Set color grading reference image.

This image colors will be used for color filter generation. Works only if color correction set as COLOR_GRADING_MODE. See [setColorCorrectionMode](set-color-correction-mode.md) for details.

#### Parameters

androidJvm

| | |
|---|---|
| bitmap | -     new color reference image |