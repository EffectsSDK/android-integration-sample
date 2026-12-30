//[tsvb](../../../index.md)/[com.effectssdk.tsvb.pipeline](../index.md)/[TextureFrame](index.md)

# TextureFrame

class [TextureFrame](index.md)@[JvmOverloads](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.jvm/-jvm-overloads/index.html)constructor(val texture: [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html), val target: [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html), val width: [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html), val height: [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html), val texMatrix: [FloatArray](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-float-array/index.html) = identity())

A frame in a GL texture, for [ImagePipeline.process](../-image-pipeline/process.md).

#### Throws

| | |
|---|---|
| [IllegalArgumentException](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-illegal-argument-exception/index.html) | if texMatrix does not contain 16 floats. |

## Constructors

| | |
|---|---|
| [TextureFrame](-texture-frame.md) | [androidJvm]<br>@[JvmOverloads](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.jvm/-jvm-overloads/index.html)<br>constructor(texture: [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html), target: [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html), width: [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html), height: [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html), texMatrix: [FloatArray](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-float-array/index.html) = identity()) |

## Properties

| Name | Summary |
|---|---|
| [height](height.md) | [androidJvm]<br>val [height](height.md): [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html) |
| [target](target.md) | [androidJvm]<br>val [target](target.md): [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html) |
| [texMatrix](tex-matrix.md) | [androidJvm]<br>val [texMatrix](tex-matrix.md): [FloatArray](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-float-array/index.html) |
| [texture](texture.md) | [androidJvm]<br>val [texture](texture.md): [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html) |
| [width](width.md) | [androidJvm]<br>val [width](width.md): [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html) |