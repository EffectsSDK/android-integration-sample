//[tsvb](../../../index.md)/[com.effectssdk.tsvb.pipeline](../index.md)/[BasePipeline](index.md)/[updateLowLightLut](update-low-light-lut.md)

# updateLowLightLut

[androidJvm]\
open fun [~~updateLowLightLut~~](update-low-light-lut.md)()

---

### Deprecated

Low light adjustment follows the scene by itself; the call has no effect.

---

Force low light lut update.

The lut follows the scene brightness on its own, this only asks for the scene to be re-analysed right away instead of waiting for the next period.

Works only if color correction is set to [ColorCorrectionMode.LOW_LIGHT_MODE](../-color-correction-mode/-l-o-w_-l-i-g-h-t_-m-o-d-e/index.md). See [setColorCorrectionMode](set-color-correction-mode.md).