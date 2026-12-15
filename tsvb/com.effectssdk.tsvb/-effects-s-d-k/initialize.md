//[tsvb](../../../index.md)/[com.effectssdk.tsvb](../index.md)/[EffectsSDK](index.md)/[initialize](initialize.md)

# initialize

[androidJvm]\
fun [~~initialize~~](initialize.md)(context: [Context](https://developer.android.com/reference/kotlin/android/content/Context.html), customerId: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), url: [URL](https://developer.android.com/reference/kotlin/java/net/URL.html)? = null, callback: (sdkStatus: [EffectsSDKStatus](../-effects-s-d-k-status/index.md)) -&gt; [Unit](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-unit/index.html))

---

### Deprecated

Authorize the factory instead: SDKFactory.create(context), then SDKFactory.auth().

---

Initialize Effects SDK.

#### Parameters

androidJvm

| | |
|---|---|
| context | current application context |
| customerId | your customer ID |
| url | license server URL |
| callback | called on a background thread with the status |

[androidJvm]\
fun [~~initialize~~](initialize.md)(context: [Context](https://developer.android.com/reference/kotlin/android/content/Context.html), customerKey: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)): [EffectsSDKStatus](../-effects-s-d-k-status/index.md)

---

### Deprecated

Authorize the factory instead: SDKFactory.create(context), then SDKFactory.authWithKey().

---

Initialize Effects SDK.

#### Return

[EffectsSDKStatus](../-effects-s-d-k-status/index.md)

#### Parameters

androidJvm

| | |
|---|---|
| context | current application context |
| customerKey | your local customer key |