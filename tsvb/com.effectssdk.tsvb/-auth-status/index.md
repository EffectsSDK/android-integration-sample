//[tsvb](../../../index.md)/[com.effectssdk.tsvb](../index.md)/[AuthStatus](index.md)

# AuthStatus

[androidJvm]\
enum class [AuthStatus](index.md) : [Enum](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-enum/index.html)&lt;[AuthStatus](index.md)&gt;

Status of the authorization of [SDKFactory](../-s-d-k-factory/index.md).

[ERROR](-e-r-r-o-r/index.md) - authorization failed with an error, no internet connection for example. [ACTIVE](-a-c-t-i-v-e/index.md) - authorization succeeded, the SDK can be used. [INACTIVE](-i-n-a-c-t-i-v-e/index.md) - there is no such license or the license is revoked. [EXPIRED](-e-x-p-i-r-e-d/index.md) - the license is expired. Contact us to update it.

## Entries

| | |
|---|---|
| [ERROR](-e-r-r-o-r/index.md) | [androidJvm]<br>[ERROR](-e-r-r-o-r/index.md) |
| [ACTIVE](-a-c-t-i-v-e/index.md) | [androidJvm]<br>[ACTIVE](-a-c-t-i-v-e/index.md) |
| [INACTIVE](-i-n-a-c-t-i-v-e/index.md) | [androidJvm]<br>[INACTIVE](-i-n-a-c-t-i-v-e/index.md) |
| [EXPIRED](-e-x-p-i-r-e-d/index.md) | [androidJvm]<br>[EXPIRED](-e-x-p-i-r-e-d/index.md) |

## Companion properties

| Name | Summary |
|---|---|
| [entries](entries.md) | [androidJvm]<br>val [entries](entries.md): [EnumEntries](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.enums/-enum-entries/index.html)&lt;[AuthStatus](index.md)&gt;<br>Returns an immutable [kotlin.enums.EnumEntries](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.enums/-enum-entries/index.html) list containing the constants of this enum type, in the order they're declared. |

## Companion functions

| Name | Summary |
|---|---|
| [valueOf](value-of.md) | [androidJvm]<br>fun [valueOf](value-of.md)(value: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)): [AuthStatus](index.md)<br>Returns the enum constant of this type with the specified name. The string must match exactly an identifier used to declare an enum constant in this type. (Extraneous whitespace characters are not permitted.) |
| [values](values.md) | [androidJvm]<br>fun [values](values.md)(): [Array](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-array/index.html)&lt;[AuthStatus](index.md)&gt;<br>Returns an array containing the constants of this enum type, in the order they're declared. |

## Properties

| Name | Summary |
|---|---|
| [code](code.md) | [androidJvm]<br>val [code](code.md): [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html) |
| `name` | [androidJvm]<br>val `name`: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html) |
| `ordinal` | [androidJvm]<br>val `ordinal`: [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html) |