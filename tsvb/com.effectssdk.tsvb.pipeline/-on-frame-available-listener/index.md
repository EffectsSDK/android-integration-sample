//[tsvb](../../../index.md)/[com.effectssdk.tsvb.pipeline](../index.md)/[OnFrameAvailableListener](index.md)

# OnFrameAvailableListener

[androidJvm]\
fun interface [OnFrameAvailableListener](index.md)

Listener for processing pipeline output

Attach it to [BasePipeline](../-base-pipeline/index.md) instance and process frames.

## Functions

| Name | Summary |
|---|---|
| [onNewFrame](on-new-frame.md) | [androidJvm]<br>abstract fun [onNewFrame](on-new-frame.md)(bitmap: [Bitmap](https://developer.android.com/reference/kotlin/android/graphics/Bitmap.html), timestamp: [Long](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-long/index.html))<br>Called on a pipeline worker thread. With asynchronous image readback the listener can receive a frame after it is sent to the output surface. Frames that come out of the graph with a zero width or height are dropped. |