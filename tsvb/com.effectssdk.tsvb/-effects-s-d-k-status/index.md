//[tsvb](../../../index.md)/[com.effectssdk.tsvb](../index.md)/[EffectsSDKStatus](index.md)

# EffectsSDKStatus

[androidJvm]\
enum [~~EffectsSDKStatus~~](index.md) : [Enum](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-enum/index.html)&lt;[EffectsSDKStatus](index.md)&gt; ---

### Deprecated

The status of the deprecated EffectsSDK.initialize(); SDKFactory.auth() and SDKFactory.authWithKey() give AuthStatus.

---

Effects SDK status

[ACTIVE](-a-c-t-i-v-e/index.md) - SDK initialized successfully. [INACTIVE](-i-n-a-c-t-i-v-e/index.md) - SDK not initialized. [EXPIRED](-e-x-p-i-r-e-d/index.md) - SDK license expired. [UNAVAILABLE](-u-n-a-v-a-i-l-a-b-l-e/index.md) - SDK can not be used on device.

## Entries

| | |
|---|---|
| [ACTIVE](-a-c-t-i-v-e/index.md) | [androidJvm]<br>[ACTIVE](-a-c-t-i-v-e/index.md) |
| [INACTIVE](-i-n-a-c-t-i-v-e/index.md) | [androidJvm]<br>[INACTIVE](-i-n-a-c-t-i-v-e/index.md) |
| [EXPIRED](-e-x-p-i-r-e-d/index.md) | [androidJvm]<br>[EXPIRED](-e-x-p-i-r-e-d/index.md) |
| [UNAVAILABLE](-u-n-a-v-a-i-l-a-b-l-e/index.md) | [androidJvm]<br>[UNAVAILABLE](-u-n-a-v-a-i-l-a-b-l-e/index.md) |

## Properties

| Name | Summary |
|---|---|
| [entries](entries.md) | [androidJvm]<br>val [entries](entries.md): [EnumEntries](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.enums/-enum-entries/index.html)&lt;[EffectsSDKStatus](index.md)&gt;<br>Returns a representation of an immutable list of all enum entries, in the order they're declared. |
| [name](../../com.effectssdk.tsvb.pipeline/-segmentation-mode/-l-a-n-d-s-c-a-p-e/index.md#-372974862%2FProperties%2F1151289774) | [androidJvm]<br>val [name](../../com.effectssdk.tsvb.pipeline/-segmentation-mode/-l-a-n-d-s-c-a-p-e/index.md#-372974862%2FProperties%2F1151289774): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html) |
| [ordinal](../../com.effectssdk.tsvb.pipeline/-segmentation-mode/-l-a-n-d-s-c-a-p-e/index.md#-739389684%2FProperties%2F1151289774) | [androidJvm]<br>val [ordinal](../../com.effectssdk.tsvb.pipeline/-segmentation-mode/-l-a-n-d-s-c-a-p-e/index.md#-739389684%2FProperties%2F1151289774): [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html) |

## Functions

| Name | Summary |
|---|---|
| [valueOf](value-of.md) | [androidJvm]<br>fun [valueOf](value-of.md)(value: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)): [EffectsSDKStatus](index.md)<br>Returns the enum constant of this type with the specified name. The string must match exactly an identifier used to declare an enum constant in this type. (Extraneous whitespace characters are not permitted.) |
| [values](values.md) | [androidJvm]<br>fun [values](values.md)(): [Array](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-array/index.html)&lt;[EffectsSDKStatus](index.md)&gt;<br>Returns an array containing the constants of this enum type, in the order they're declared. |