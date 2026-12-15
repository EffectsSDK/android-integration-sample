//[tsvb](../../index.md)/[com.effectssdk.tsvb](index.md)

# Package-level declarations

## Types

| Name | Summary |
|---|---|
| [AuthResult](-auth-result/index.md) | [androidJvm]<br>data class [AuthResult](-auth-result/index.md)(val status: [AuthStatus](-auth-status/index.md))<br>Result of the authorization of [SDKFactory](-s-d-k-factory/index.md). |
| [AuthStatus](-auth-status/index.md) | [androidJvm]<br>enum [AuthStatus](-auth-status/index.md) : [Enum](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-enum/index.html)&lt;[AuthStatus](-auth-status/index.md)&gt; <br>Status of the authorization of [SDKFactory](-s-d-k-factory/index.md). |
| [Camera](-camera/index.md) | [androidJvm]<br>enum [Camera](-camera/index.md) : [Enum](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-enum/index.html)&lt;[Camera](-camera/index.md)&gt; <br>Available cameras. |
| [EffectsSDK](-effects-s-d-k/index.md) | [androidJvm]<br>object [EffectsSDK](-effects-s-d-k/index.md) |
| [EffectsSDKStatus](-effects-s-d-k-status/index.md) | [androidJvm]<br>enum [~~EffectsSDKStatus~~](-effects-s-d-k-status/index.md) : [Enum](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-enum/index.html)&lt;[EffectsSDKStatus](-effects-s-d-k-status/index.md)&gt; <br>Effects SDK status |
| [FPSListener](-f-p-s-listener/index.md) | [androidJvm]<br>fun interface [FPSListener](-f-p-s-listener/index.md)<br>This listener used to preference monitor. |
| [LutProvider](-lut-provider/index.md) | [androidJvm]<br>class [~~LutProvider~~](-lut-provider/index.md)(context: [Context](https://developer.android.com/reference/kotlin/android/content/Context.html)) |
| [SDKFactory](-s-d-k-factory/index.md) | [androidJvm]<br>interface [SDKFactory](-s-d-k-factory/index.md)<br>The entry point of the SDK: creates the pipelines. Obtain it with [SDKFactory.create](-s-d-k-factory/-companion/create.md) and authorize it with [auth](-s-d-k-factory/auth.md) or [authWithKey](-s-d-k-factory/auth-with-key.md) before creating pipelines. Release it with [release](-s-d-k-factory/release.md) when it is not needed: the pipelines created keep working. |