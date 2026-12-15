//[tsvb](../../../index.md)/[com.effectssdk.tsvb.pipeline](../index.md)/[BasePipeline](index.md)/[setPortraitLightingOptions](set-portrait-lighting-options.md)

# setPortraitLightingOptions

[androidJvm]\
open fun [setPortraitLightingOptions](set-portrait-lighting-options.md)(options: [PortraitLightingOptions](../-portrait-lighting-options/index.md))

Set portrait lighting options.

Options see in [PortraitLightingOptions](../-portrait-lighting-options/index.md). Every field is set: to change one, pass a copy of [getPortraitLightingOptions](get-portrait-lighting-options.md) with it changed. Values are clamped into 0..1; a non-finite value is ignored (that field keeps its value).

The options keep their values while portrait lighting is disabled. See [enablePortraitLighting](enable-portrait-lighting.md).

#### Parameters

androidJvm

| | |
|---|---|
| options | -     portrait lighting options |