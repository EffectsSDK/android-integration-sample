//[tsvb](../../../index.md)/[com.effectssdk.tsvb](../index.md)/[SDKFactory](index.md)/[authWithKey](auth-with-key.md)

# authWithKey

[androidJvm]\
abstract fun [authWithKey](auth-with-key.md)(key: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)): [AuthResult](../-auth-result/index.md)

Authorize the factory with a secret license key, without web requests. Internet connection is not required.

Runs on the calling thread.

#### Return

the result; pipelines can be created if it is [AuthStatus.ACTIVE](../-auth-status/-a-c-t-i-v-e/index.md)

#### Parameters

androidJvm

| | |
|---|---|
| key | your secret license key. Do not reveal it. |