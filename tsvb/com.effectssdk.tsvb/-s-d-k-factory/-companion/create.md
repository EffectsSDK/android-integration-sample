//[tsvb](../../../../index.md)/[com.effectssdk.tsvb](../../index.md)/[SDKFactory](../index.md)/[Companion](index.md)/[create](create.md)

# create

[androidJvm]\

@[JvmStatic](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.jvm/-jvm-static/index.html)

fun [create](create.md)(context: [Context](https://developer.android.com/reference/kotlin/android/content/Context.html)): [SDKFactory](../index.md)

Create a factory, not authorized: authorize it with [auth](../auth.md) or [authWithKey](../auth-with-key.md) before creating pipelines. Each factory is authorized on its own.

#### Parameters

androidJvm

| | |
|---|---|
| context | current context |

#### Throws

| | |
|---|---|
| [UnsupportedOperationException](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-unsupported-operation-exception/index.html) | if the device does not support OpenGL ES 3.0, which the SDK requires |