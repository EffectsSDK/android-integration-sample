//[tsvb](../../../index.md)/[com.effectssdk.tsvb](../index.md)/[LutProvider](index.md)

# LutProvider

[androidJvm]\
class [~~LutProvider~~](index.md)(context: [Context](https://developer.android.com/reference/kotlin/android/content/Context.html))---

### Deprecated

Use BasePipeline.enableColorCorrectionWithLutData() with the contents of the .cube file: context.assets.open(path).readBytes().

---

## Constructors

| | |
|---|---|
| [LutProvider](-lut-provider.md) | [androidJvm]<br>constructor(context: [Context](https://developer.android.com/reference/kotlin/android/content/Context.html)) |

## Types

| Name | Summary |
|---|---|
| [Companion](-companion/index.md) | [androidJvm]<br>object [Companion](-companion/index.md) |

## Functions

| Name | Summary |
|---|---|
| [loadCubeLut](load-cube-lut.md) | [androidJvm]<br>fun [loadCubeLut](load-cube-lut.md)(assetPath: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)): [CubeImageFilter](../../com.effectssdk.tsvb.models/-cube-image-filter/index.md) |