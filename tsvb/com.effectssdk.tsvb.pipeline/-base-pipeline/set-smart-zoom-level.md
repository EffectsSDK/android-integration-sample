//[tsvb](../../../index.md)/[com.effectssdk.tsvb.pipeline](../index.md)/[BasePipeline](index.md)/[setSmartZoomLevel](set-smart-zoom-level.md)

# setSmartZoomLevel

[androidJvm]\
open fun [setSmartZoomLevel](set-smart-zoom-level.md)(level: [Float](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-float/index.html))

Set smart zoom level: how much of the frame the face should fill, higher is closer. See [enableSmartZoom](enable-smart-zoom.md).

#### Parameters

androidJvm

| | |
|---|---|
| level | -     zoom level, clamped into 0..1; a non-finite value is ignored. Default 0.8. |