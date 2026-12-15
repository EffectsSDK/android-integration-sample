//[tsvb](../../../index.md)/[com.effectssdk.tsvb.pipeline](../index.md)/[ImagePipeline](index.md)/[process](process.md)

# process

[androidJvm]\
abstract fun [process](process.md)(frame: [Bitmap](https://developer.android.com/reference/kotlin/android/graphics/Bitmap.html))

Process [Bitmap](https://developer.android.com/reference/kotlin/android/graphics/Bitmap.html), asynchronously.

The result is delivered to the output surface and to the [OnFrameAvailableListener](../-on-frame-available-listener/index.md), see [BasePipeline.setOutputSurface](../-base-pipeline/set-output-surface.md) and [BasePipeline.setOnFrameAvailableListener](../-base-pipeline/set-on-frame-available-listener.md).

#### Parameters

androidJvm

| | |
|---|---|
| frame | -     image to process |

[androidJvm]\
abstract fun [process](process.md)(frame: [Bitmap](https://developer.android.com/reference/kotlin/android/graphics/Bitmap.html), timestamp: [Long](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-long/index.html))

Process [Bitmap](https://developer.android.com/reference/kotlin/android/graphics/Bitmap.html) with timestamp.

#### Parameters

androidJvm

| | |
|---|---|
| frame | -     image to process |
| timestamp | -     frame timestamp, in microseconds |

[androidJvm]\
abstract fun [process](process.md)(frame: [TextureFrame](../-texture-frame/index.md)): [TextureFrame](../-texture-frame/index.md)?

Process a frame in a GL texture of the application, synchronously.

The pipeline is to be created with the EGLContext of the application, see the eglContext of [com.effectssdk.tsvb.SDKFactory.createImagePipeline](../../com.effectssdk.tsvb/-s-d-k-factory/create-image-pipeline.md). Call it on a thread where a context of that share group is current: the pipeline waits on the GPU for what this context has drawn to the texture, and the returned texture is ready to be read in this context.

The result also goes to the output surface and the [OnFrameAvailableListener](../-on-frame-available-listener/index.md), see setOutputSurface and setOnFrameAvailableListener: a thread of the pipeline draws it after this returns, and only the latest result is drawn if it is late. With no effect enabled, [frame](process.md) is drawn before this returns, as the application may change it then. The Bitmap for the listener costs a read of the frame from the GPU: set the listener only when needed.

The output surface of such a pipeline shows the frames in textures only, not those of [Bitmap](https://developer.android.com/reference/kotlin/android/graphics/Bitmap.html) or [Image](https://developer.android.com/reference/kotlin/android/media/Image.html): they still go to the listener.

#### Return

the processed frame: a GL_TEXTURE_2D of the pipeline, valid until the next call with a texture and until release, not to be changed. With no effect enabled, [frame](process.md) itself (mirrored by its matrix with setFlipX). null if the frame is lost: the reason is in logcat.

#### Parameters

androidJvm

| | |
|---|---|
| frame | -     the frame to process, upright. |

[androidJvm]\
abstract fun [process](process.md)(frame: [TextureFrame](../-texture-frame/index.md), timestamp: [Long](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-long/index.html)): [TextureFrame](../-texture-frame/index.md)?

Process a frame in a GL texture with timestamp, as [process](process.md).

#### Parameters

androidJvm

| | |
|---|---|
| frame | -     the frame to process, upright. |
| timestamp | -     frame timestamp, in microseconds |

[androidJvm]\
open fun [~~process~~](process.md)(frame: [Image](https://developer.android.com/reference/kotlin/android/media/Image.html))

---

### Deprecated

Use methods for bitmap/image instance directly

---

Process [Image](https://developer.android.com/reference/kotlin/android/media/Image.html).

#### Parameters

androidJvm

| | |
|---|---|
| frame | -     image to process |

[androidJvm]\
open fun [~~process~~](process.md)(frame: [Image](https://developer.android.com/reference/kotlin/android/media/Image.html), timestamp: [Long](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-long/index.html))

---

### Deprecated

Use methods for bitmap/image instance directly

---

Process [Image](https://developer.android.com/reference/kotlin/android/media/Image.html) with timestamp.

#### Parameters

androidJvm

| | |
|---|---|
| frame | -     image to process |
| timestamp | -     frame timestamp, in microseconds |