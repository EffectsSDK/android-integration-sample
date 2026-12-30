//[tsvb](../../../index.md)/[com.effectssdk.tsvb.pipeline](../index.md)/[PipelineError](index.md)

# PipelineError

[androidJvm]\
enum class [PipelineError](index.md) : [Enum](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-enum/index.html)&lt;[PipelineError](index.md)&gt;

The result of a call that enables an effect.

## Entries

| | |
|---|---|
| [OK](-o-k/index.md) | [androidJvm]<br>[OK](-o-k/index.md)<br>Success. |
| [INVALID_ARGUMENT](-i-n-v-a-l-i-d_-a-r-g-u-m-e-n-t/index.md) | [androidJvm]<br>[INVALID_ARGUMENT](-i-n-v-a-l-i-d_-a-r-g-u-m-e-n-t/index.md)<br>One or more arguments are incorrect. |
| [NO_FEATURES_ENABLED](-n-o_-f-e-a-t-u-r-e-s_-e-n-a-b-l-e-d/index.md) | [androidJvm]<br>[NO_FEATURES_ENABLED](-n-o_-f-e-a-t-u-r-e-s_-e-n-a-b-l-e-d/index.md)<br>No effect is enabled: processing has nothing to do. |
| [ENGINE_INITIALIZATION_ERROR](-e-n-g-i-n-e_-i-n-i-t-i-a-l-i-z-a-t-i-o-n_-e-r-r-o-r/index.md) | [androidJvm]<br>[ENGINE_INITIALIZATION_ERROR](-e-n-g-i-n-e_-i-n-i-t-i-a-l-i-z-a-t-i-o-n_-e-r-r-o-r/index.md)<br>Failure to initialize: the hardware or software is not supported. |
| [RESOURCE_ALLOCATION_ERROR](-r-e-s-o-u-r-c-e_-a-l-l-o-c-a-t-i-o-n_-e-r-r-o-r/index.md) | [androidJvm]<br>[RESOURCE_ALLOCATION_ERROR](-r-e-s-o-u-r-c-e_-a-l-l-o-c-a-t-i-o-n_-e-r-r-o-r/index.md)<br>Not enough memory, disk space, video memory, etc. |
| [NOT_SUPPORTED_BY_BACKEND](-n-o-t_-s-u-p-p-o-r-t-e-d_-b-y_-b-a-c-k-e-n-d/index.md) | [androidJvm]<br>[NOT_SUPPORTED_BY_BACKEND](-n-o-t_-s-u-p-p-o-r-t-e-d_-b-y_-b-a-c-k-e-n-d/index.md)<br>The effect is not available on the current backend. |
| [ENABLED_UNSUPPORTED_FEATURES](-e-n-a-b-l-e-d_-u-n-s-u-p-p-o-r-t-e-d_-f-e-a-t-u-r-e-s/index.md) | [androidJvm]<br>[ENABLED_UNSUPPORTED_FEATURES](-e-n-a-b-l-e-d_-u-n-s-u-p-p-o-r-t-e-d_-f-e-a-t-u-r-e-s/index.md)<br>An enabled effect is not available on the requested backend. |
| [INVALID_USAGE](-i-n-v-a-l-i-d_-u-s-a-g-e/index.md) | [androidJvm]<br>[INVALID_USAGE](-i-n-v-a-l-i-d_-u-s-a-g-e/index.md)<br>The call breaks a requirement of the SDK's documentation, for one on a released pipeline. |

## Companion properties

| Name | Summary |
|---|---|
| [entries](entries.md) | [androidJvm]<br>val [entries](entries.md): [EnumEntries](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.enums/-enum-entries/index.html)&lt;[PipelineError](index.md)&gt;<br>Returns an immutable [kotlin.enums.EnumEntries](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.enums/-enum-entries/index.html) list containing the constants of this enum type, in the order they're declared. |

## Companion functions

| Name | Summary |
|---|---|
| [valueOf](value-of.md) | [androidJvm]<br>fun [valueOf](value-of.md)(value: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)): [PipelineError](index.md)<br>Returns the enum constant of this type with the specified name. The string must match exactly an identifier used to declare an enum constant in this type. (Extraneous whitespace characters are not permitted.) |
| [values](values.md) | [androidJvm]<br>fun [values](values.md)(): [Array](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-array/index.html)&lt;[PipelineError](index.md)&gt;<br>Returns an array containing the constants of this enum type, in the order they're declared. |

## Properties

| Name | Summary |
|---|---|
| `name` | [androidJvm]<br>val `name`: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html) |
| `ordinal` | [androidJvm]<br>val `ordinal`: [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html) |