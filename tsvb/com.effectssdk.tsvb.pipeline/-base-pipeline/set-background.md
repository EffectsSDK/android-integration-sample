//[tsvb](../../../index.md)/[com.effectssdk.tsvb.pipeline](../index.md)/[BasePipeline](index.md)/[setBackground](set-background.md)

# setBackground

[androidJvm]\
abstract fun [setBackground](set-background.md)(bitmap: [Bitmap](https://developer.android.com/reference/kotlin/android/graphics/Bitmap.html)?)

Set the image of background replacement, see [enableReplaceBackground](enable-replace-background.md).

Background image will be resized if actual frame size is different. The pipeline keeps a copy: later changes of [bitmap](set-background.md) are not seen.

#### Parameters

androidJvm

| | |
|---|---|
| bitmap | -     new background image, null for a transparent background |