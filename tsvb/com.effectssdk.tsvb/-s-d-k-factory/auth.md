//[tsvb](../../../index.md)/[com.effectssdk.tsvb](../index.md)/[SDKFactory](index.md)/[auth](auth.md)

# auth

[androidJvm]\
abstract fun [auth](auth.md)(customerId: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), apiUrl: [URL](https://developer.android.com/reference/kotlin/java/net/URL.html)? = null, callback: (result: [AuthResult](../-auth-result/index.md)) -&gt; [Unit](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-unit/index.html))

Authorize the factory: request the license of [customerId](auth.md) from the license server. Internet connection is required, the application needs the android.permission.INTERNET permission (merged from the manifest of the SDK).

Pipelines can be created once [callback](auth.md) gets [AuthStatus.ACTIVE](../-auth-status/-a-c-t-i-v-e/index.md), in the callback too: the async creation methods called meanwhile wait for the authorization.

#### Parameters

androidJvm

| | |
|---|---|
| customerId | your customer ID |
| apiUrl | URL of a custom license server, null for the default one |
| callback | called on a background thread of the factory with the result |