![Effects SDK logo](assets/Logo.png "a title")

# Android video effects SDK

Add real-time AI video enhancement that makes video meeting experience more effective and comfortable to your application in a few hours.

Introducing our powerful and advanced SDK for video communication products. With our SDK, you can elevate your video
conferencing experience with features like background blur, virtual background, auto-framing or smart zoom, beautification, portrait
lighting, sharpening, and automatic color correction.

Our background blur feature helps you maintain your privacy and professionalism during video calls by blurring out the background behind
you. Virtual background takes it one step further by allowing you to replace your real background with a custom image of your
choice, or with transparency.

With our auto-framing or smart zoom feature, you no longer have to worry about staying in frame during your video calls. Our SDK
automatically adjusts the camera's field of view to keep you centered in the frame, even if you move around.

Our beautification feature enhances your appearance during video calls by smoothing out skin tones, removing blemishes, and adjusting
lighting to create a more polished look. Portrait lighting lights up your face and darkens the background, and sharpening makes the
picture crisper.

Finally, our color effects improve the overall image quality, even in low-light environments or with poor quality cameras: automatic
color correction, color grading by a reference image, color filters (LUT), low light adjustment and noise suppression.

[Class reference](index.md)

## Requirements

- Android 5.0 (API 21) or newer.
- OpenGL ES 3.1 or newer.
- ABIs: `arm64-v8a`, `armeabi-v7a`.
- For `CameraPipeline`, declare `android.permission.CAMERA` in the app manifest and obtain the runtime permission before starting the
  camera.
- Internet connection for the authorization with `SDKFactory.auth()`. The `android.permission.INTERNET` permission is merged from the
  manifest of the SDK. `SDKFactory.authWithKey()` works offline.

## How to use

### Preparation

1. Add the SDK to your project:
    - from Maven Central: `implementation("ai.effectssdk:video:$version")`, the dependencies come with it;
    - or as an AAR file: import it with the Android Studio interface, or add it to your Gradle script manually, and add its dependencies:
        - `implementation("androidx.core:core-ktx:$coreKtxVersion")`
        - `implementation("androidx.camera:camera-core:$androidXCameraVersion")`
        - `implementation("androidx.camera:camera-camera2:$androidXCameraVersion")`
        - `implementation("androidx.camera:camera-lifecycle:$androidXCameraVersion")`
2. Create an `SDKFactory` with `SDKFactory.create(context)`. It loads the native library: there is no separate initialization.
3. Authorize the factory: `factory.auth(customerId) { result -> }` with your customer ID, or `factory.authWithKey(key)` with a secret
   license key. Each factory is authorized on its own.
4. Once `result.status` is `AuthStatus.ACTIVE`, create pipelines with the factory.

### Pipelines

- `CameraPipeline` handles the camera input itself (CameraX): call `startPipeline()` to run it, `stopPipeline()` to stop it,
  `switchCamera()` and `setResolution()` to change the camera.
- `ImagePipeline` accepts a `Bitmap` or a GL texture via `process(TextureFrame)`.

Both deliver the result:

- to a `Surface` via `setOutputSurface()`. If you create an image pipeline with an `eglContext`, only texture input is drawn
  to this surface. Bitmap input still goes to the listener.
- to an `OnFrameAvailableListener` as a `Bitmap`, see `setOnFrameAvailableListener()`. Reading the frame from the GPU costs time: set the
  listener only when you need the bitmaps.

### Effects

The effects are enabled and disabled one by one, in any combination, at any time:

| Effect                 | Control                                                                                                                                                                                                                                                                                                                            |
|------------------------|------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Background blur        | `enableBlurBackground(power)`, `disableBlurBackground()`, `getBlurBackgroundPower()`, `setBlurPower(power)`                                                                                                                                                                                                                        |
| Background replacement | `enableReplaceBackground()`, `disableReplaceBackground()`, `setBackground(bitmap)`; `setBackground(null)` makes the background transparent. With blur on, the new background is blurred too                                                                                                                                        |
| Beautification         | `enableBeautification()`, `disableBeautification()`, `setBeautificationLevel(level)`                                                                                                                                                                                                                                               |
| Smart zoom             | `enableSmartZoom()`, `disableSmartZoom()`, `setSmartZoomLevel(level)`                                                                                                                                                                                                                                                              |
| Portrait lighting      | `enablePortraitLighting()`, `disablePortraitLighting()`, `setPortraitLightingOptions(options)`                                                                                                                                                                                                                                     |
| Sharpening             | `enableSharpening()`, `disableSharpening()`, `setSharpeningPower(power)`                                                                                                                                                                                                                                                           |
| Color correction       | `enableColorCorrection()` (automatic), `enableColorCorrectionWithReference(bitmap)` (grading), `enableColorCorrectionWithLutData(bytes)` / `enableColorCorrectionWithLutFile(path)` (.cube LUT), `disableColorCorrection()`, `setColorCorrectionPower(power)`, `setColorCorrectionConfig(config)`. The four are mutually exclusive |
| Low light adjustment   | `enableLowLightAdjustment()`, `disableLowLightAdjustment()`, `setLowLightAdjustmentPower(power)`                                                                                                                                                                                                                                   |
| Noise suppression      | `enableNoiseSuppression()`, `disableNoiseSuppression()`                                                                                                                                                                                                                                                                            |

The `isXxxEnabled()` methods report the state of individual effects. The color correction API provides getters for its configuration
and power.

- The `enable` methods return a `PipelineError`: `PipelineError.OK`, or why the effect is not enabled.
- Effect strengths are generally clamped to `[0, 1]`. `ColorCorrectionConfig` also has signed adjustments, such as exposure
  in `[-1, 1]`, and an update interval in milliseconds.
- The methods can be called from any thread. They are synchronous: an `enable` method returns once the effect is on. The first one that
  needs segmentation or face detection prepares the model and may take a few seconds: better not to call it on the main thread.
- `setSegmentationMode()` selects the segmentation model: `AUTO` follows the orientation of the device, `PORTRAIT` and `LANDSCAPE` fix it.

### Code example

#### Authorization

```kotlin
val factory = SDKFactory.create(context)

factory.auth(customerId) { result ->
    // On a background thread of the factory.
    if (result.status == AuthStatus.ACTIVE) {
        // Create a camera or image pipeline with factory.
    }
}
```

Or offline, on the calling thread:

```kotlin
val factory = SDKFactory.create(context)
if (factory.authWithKey(licenseKey).status == AuthStatus.ACTIVE) {
    // Create a camera or image pipeline with factory.
}
```

The SDK manifest requires OpenGL ES 3.1. The runtime check in `SDKFactory.create()` throws `UnsupportedOperationException`
for versions below 3.1. Release the factory with `factory.release()` when you no longer need it. Existing pipelines keep working.

#### Camera pipeline

Start the pipeline after the app has camera permission and the output surface is ready.

```kotlin
val pipeline = factory.createCameraPipeline(
    context,
    resolution = Size(1280, 720),
    camera = Camera.FRONT,
)

// Off the main thread: the first effect prepares the model.
val blur = pipeline.enableBlurBackground(0.6f)
val beauty = pipeline.enableBeautification()
if (blur != PipelineError.OK || beauty != PipelineError.OK) {
    Log.w("CameraSample", "Continuing with available effects (blur=$blur, beauty=$beauty)")
}

pipeline.setOutputSurface(surfaceHolder.surface)
pipeline.startPipeline()

// ...

pipeline.release()
```

#### Image pipeline

```kotlin
val pipeline = factory.createImagePipeline(context)

pipeline.setBackground(backgroundBitmap)
val replacement = pipeline.enableReplaceBackground()
if (replacement != PipelineError.OK) {
    Log.w("ImageSample", "Continuing without background replacement ($replacement)")
}

pipeline.setOnFrameAvailableListener { bitmap, timestamp ->
    // Handle the result here, on a thread of the pipeline.
}

pipeline.process(bitmap)
```

`process(Bitmap)` copies the bitmap and returns immediately, so you can reuse the bitmap right after the call. The pipeline processes
one frame at a time and keeps only the latest pending frame. Pass timestamps in microseconds to the overloads that accept a timestamp.
Call `pipeline.release()` when you no longer need the pipeline.

#### GL texture input

Create the image pipeline once with your renderer's current `EGLContext`. Process each texture on a thread where a context in that
share group is current.

```kotlin
// Once, on the GL thread after making the renderer's context current:
val eglContext = EGL14.eglGetCurrentContext()
check(eglContext != EGL14.EGL_NO_CONTEXT)
val pipeline = factory.createImagePipeline(context, eglContext = eglContext)

// For each SurfaceTexture frame, on the GL thread:
surfaceTexture.updateTexImage()
surfaceTexture.getTransformMatrix(texMatrix)
val input = TextureFrame(textureId, GLES11Ext.GL_TEXTURE_EXTERNAL_OES, width, height, texMatrix)
val output = pipeline.process(input)
if (output != null) {
    // Draw output.texture (output.target) with output.texMatrix.
}
```

`process(TextureFrame)` is synchronous. An SDK-owned output texture is ready to read in your context and valid until the next texture
call or until `release()`. With no active effect, the result uses the input texture and may carry an updated texture matrix. A dropped
frame returns `null`. The result also goes to the output surface and the listener if they are set.

### Color filter example

Extract `CS_1.CUBE` from [luts.zip](luts.zip) into your app's assets. Load it and check the result of enabling the filter.

```kotlin
val cubeData = context.assets.open("CS_1.CUBE").use { it.readBytes() }
val result = pipeline.enableColorCorrectionWithLutData(cubeData)
if (result == PipelineError.OK) {
    pipeline.setColorCorrectionPower(1f)
}
```

|                                               |                                              |                                               |
|-----------------------------------------------|----------------------------------------------|-----------------------------------------------|
| Original image                                | CS 1                                         | CS 2                                          |
| ![alt text](assets/origin.jpg "CS 1 example") | ![alt text](assets/CS_1.jpg "CS 1 example")  | ![alt text](assets/CS_2.jpg "CS 1 example")   |
| CS 3                                          | CS 4                                         | CS 5                                          |
| ![alt text](assets/CS_3.jpg "CS 1 example")   | ![alt text](assets/CS_4.jpg "CS 1 example")  | ![alt text](assets/CS_5.jpg "CS 1 example")   |
| CS 6                                          | CS 7                                         | CS 8                                          |
| ![alt text](assets/CS_6.jpg "CS 1 example")   | ![alt text](assets/CS_7.jpg "CS 1 example")  | ![alt text](assets/CS_8.jpg "CS 1 example")   |
| CS 9                                          | CS 10                                        | CS 11                                         |
| ![alt text](assets/CS_9.jpg "CS 1 example")   | ![alt text](assets/CS_10.jpg "CS 1 example") | ![alt text](assets/CS_11.jpg "CS 11 example") |
| CS 12                                         | CS 13                                        | CS 14                                         |
| ![alt text](assets/CS_12.jpg "CS 1 example")  | ![alt text](assets/CS_13.jpg "CS 1 example") | ![alt text](assets/CS_14.jpg "CS 1 example")  |
| CS 15                                         | CS 16                                        | CS 17                                         |
| ![alt text](assets/CS_15.jpg "CS 1 example")  | ![alt text](assets/CS_16.jpg "CS 1 example") | ![alt text](assets/CS_17.jpg "CS 1 example")  |
| CS 18                                         | CS 19                                        | CS 20                                         |
| ![alt text](assets/CS_18.jpg "CS 1 example")  | ![alt text](assets/CS_19.jpg "CS 1 example") | ![alt text](assets/CS_20.jpg "CS 1 example")  |

## Migration from 2.6.x to 2.7.x

### Use createPipeline methods from EffectsSdkFactory()

Version 2.6.x

```kotlin
private val sdkFactory = EffectsSDK.createSDKFactory()
private val pipeline = sdkFactory.createImagePipelineBuilder()
    .setContext(context)
    //pipeline options
    .build()
```

Version 2.7.x

```kotlin
private val sdkFactory = EffectsSDK.createSDKFactory()
private val pipeline = sdkFactory.createImagePipeline(
    context = appContext,
    //pipeline options
)
```

### Pass images to ImagePipeline directly

Version 2.6.x

```kotlin
private val sdkFactory = EffectsSDK.createSDKFactory()
private val frameFactory = sdkFactory.createFrameFactory()

private val pipeline = sdkFactory.createImagePipeline(
    //options
)

pipeline.process(frameFactory.createARGB(bitmap))
```

Version 2.7.x

```kotlin
private val sdkFactory = EffectsSDK.createSDKFactory()

private val pipeline = sdkFactory.createImagePipeline(
    //options
)

pipeline.process(bitmap)
```

## Migration from 2.15.x to 3.0.x

Version 3.0 runs on the native engine shared with the other Effects SDK platforms. Many 2.x entry points remain available as deprecated
API. Rebuild the app and any libraries compiled against 2.15.x. Some calls also need source changes, as described below.

### Dependencies

Flogger, Guava and jsr305 are not needed anymore: remove them unless your application uses them. The SDK needs `androidx.core:core-ktx`
and CameraX (`camera-core`, `camera-camera2`, `camera-lifecycle`), see [Preparation](#preparation).

### Authorization: SDKFactory instead of EffectsSDK

`EffectsSDK.initialize()` and `EffectsSDK.createSDKFactory()` are replaced by a factory that is created and authorized directly. No
initialization in the `Application` class is needed.

Version 2.15.x

```kotlin
EffectsSDK.initialize(context, customerId) { status ->
    if (status == EffectsSDKStatus.ACTIVE) {
        val sdkFactory = EffectsSDK.createSDKFactory()
        // create pipelines
    }
}
```

Version 3.0.x

```kotlin
val sdkFactory = SDKFactory.create(context)
sdkFactory.auth(customerId) { result ->
    if (result.status == AuthStatus.ACTIVE) {
        // create pipelines
    }
}
```

| 2.15.x                                          | 3.0.x                                                                     |
|-------------------------------------------------|---------------------------------------------------------------------------|
| `EffectsSDK.initialize(context, id, url, cb)`   | `SDKFactory.create(context)`, then `auth(id, url, cb)`                    |
| `EffectsSDK.initialize(context, key)`           | `SDKFactory.create(context)`, then `authWithKey(key)`                     |
| `EffectsSDK.createSDKFactory()`                 | `SDKFactory.create(context)`                                              |
| `EffectsSDK.getSdkStatus()`, `EffectsSDKStatus` | `AuthResult.status`, `AuthStatus` (the result of `auth` or `authWithKey`) |

### Pipeline creation

The factory accepts the effect parameters `mode`, `blurPower`, `colorCorrectionMode`, `gradingReference`,
`colorFilterStrength` and `isBeautificationEnabled`. The `createLiteCameraPipeline` and `createLiteImagePipeline` methods
and their async variants use the same engine as the standard pipelines. The engine controls segmentation and face detection
cadence independently of the gap arguments.

`createImagePipeline()` and `createImagePipelineAsync()` now take an optional `eglContext` for GL texture input. Kotlin callers can omit
it when processing bitmaps. For an async call with a positional callback, pass it as `callback = ...` or use a trailing lambda.
Java callers must pass an EGL context or `null` in the new argument position.

### Background controls after creation

Blur and replacement can be enabled together, which blurs the replacement background. Use `setBlurPower(power)` to adjust active blur.

| 2.15.x                                                   | 3.0.x                                                       |
|----------------------------------------------------------|-------------------------------------------------------------|
| `setMode(PipelineMode.BLUR)`                             | `enableBlurBackground(power)`                               |
| `setMode(PipelineMode.REPLACE)`, `setBackground(bitmap)` | `setBackground(bitmap)`, `enableReplaceBackground()`        |
| `setMode(PipelineMode.REMOVE)`                           | `setBackground(null)`, `enableReplaceBackground()`          |
| `setMode(PipelineMode.NO_EFFECT)`                        | `disableBlurBackground()`, `disableReplaceBackground()`     |
| `getMode()`                                              | `isBlurBackgroundEnabled()`, `isReplaceBackgroundEnabled()` |
| `getBlurPower()`                                         | `getBlurBackgroundPower()`                                  |

### Color effect controls after creation

Low light adjustment now has its own enable and disable methods. Noise suppression was already independent in 2.15.x and can still
be combined with color correction.

| 2.15.x                                                                                            | 3.0.x                                                                                                   |
|---------------------------------------------------------------------------------------------------|---------------------------------------------------------------------------------------------------------|
| `setColorCorrectionMode(COLOR_CORRECTION_MODE)`                                                   | `enableColorCorrection()`                                                                               |
| `setColorCorrectionMode(COLOR_GRADING_MODE)`, `setColorGradingReferenceImage(bitmap)`             | `enableColorCorrectionWithReference(bitmap)`                                                            |
| `setColorCorrectionMode(PRESET_MODE)`, `setImageFilter(filter)`, `LutProvider`, `CubeImageFilter` | `enableColorCorrectionWithLutData(bytes)` or `enableColorCorrectionWithLutFile(path)` with a .cube file |
| `setColorCorrectionMode(LOW_LIGHT_MODE)`                                                          | `enableLowLightAdjustment()`                                                                            |
| `setColorCorrectionMode(NO_FILTER_MODE)`                                                          | `disableColorCorrection()`, `disableLowLightAdjustment()`                                               |
| `setColorFilterStrength(strength)`, `getColorFilterStrength()`                                    | `setColorCorrectionPower(power)`, `getColorCorrectionPower()`                                           |
| `setLowLightConfig(config)`, `setLowLightPower(power)`                                            | `setLowLightAdjustmentPower(power)`                                                                     |
| `updateLowLightLut()`                                                                             | not needed: low light adjustment follows the scene by itself                                            |

### Other effects: enable(Boolean) is replaced by enable/disable pairs

| 2.15.x                                                          | 3.0.x                                                                                                               |
|-----------------------------------------------------------------|---------------------------------------------------------------------------------------------------------------------|
| `enableBeautification(enable)`                                  | `enableBeautification()`, `disableBeautification()`                                                                 |
| `setBeautificationPower(power)`                                 | `setBeautificationLevel(level)`                                                                                     |
| `enablePortraitLighting(enable)`                                | `enablePortraitLighting()`, `disablePortraitLighting()`                                                             |
| `enableNoiseSuppression(enable)`                                | `enableNoiseSuppression()`, `disableNoiseSuppression()`                                                             |
| `enableSharpening(enable)`                                      | `enableSharpening()`, `disableSharpening()`                                                                         |
| `setSharpeningStrength(s)`, `getSharpeningStrength()`           | `setSharpeningPower(power)`, `getSharpeningPower()`                                                                 |
| `setZoomLevel(zoomLevel)`, `getZoomLevel()`                     | `enableSmartZoom()`, `setSmartZoomLevel(zoomLevel / 100f)`, `getSmartZoomLevel()`; `disableSmartZoom()` for level 0 |
| `setSegmentationGap()`, `setFaceDetectionGap()` and the getters | The engine controls detection cadence.                                                                              |

### Removed

- `ImagePipeline.process(Frame)`, `Frame`, `ImageFormat`, `FrameFactory` and the `process(Image)` overloads. Convert software input to a
  `Bitmap` and call `process(Bitmap)`, or supply a texture via `process(TextureFrame)`.
- `EffectsSDKCameraHelper`, `PipelineProfile`, `PipelineInputType`: helper classes of the 2.x engine, not meant for applications.

### Behavior changes

- The `enable` methods return a `PipelineError`. Check for `PipelineError.OK`. Use the corresponding enable and disable methods in
  place of the Boolean overloads.
- Effect configuration is synchronous. The first effect that needs segmentation or face detection prepares the model and may take
  a few seconds, so call it off the main thread. Texture input follows the [GL thread requirements](#gl-texture-input).
- `ImagePipeline.process(Bitmap)` copies the bitmap so you can reuse it right after the call. The pipeline keeps only the latest
  pending frame.
