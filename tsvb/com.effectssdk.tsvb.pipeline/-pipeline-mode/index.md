//[tsvb](../../../index.md)/[com.effectssdk.tsvb.pipeline](../index.md)/[PipelineMode](index.md)

# PipelineMode

[androidJvm]\
enum class [~~PipelineMode~~](index.md) : [Enum](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-enum/index.html)&lt;[PipelineMode](index.md)&gt; ---

### Deprecated

The background effects are enabled one by one, and blur and replacement may be on together: see BasePipeline.enableBlurBackground(), enableReplaceBackground() and setBackground().

---

Available options for background.

[REMOVE](-r-e-m-o-v-e/index.md) - remove background and make it transparent. [REPLACE](-r-e-p-l-a-c-e/index.md) - replace background to custom image. [BLUR](-b-l-u-r/index.md) - blur background. [NO_EFFECT](-n-o_-e-f-f-e-c-t/index.md) - save background as is.

## Entries

| | |
|---|---|
| [REMOVE](-r-e-m-o-v-e/index.md) | [androidJvm]<br>[REMOVE](-r-e-m-o-v-e/index.md) |
| [REPLACE](-r-e-p-l-a-c-e/index.md) | [androidJvm]<br>[REPLACE](-r-e-p-l-a-c-e/index.md) |
| [BLUR](-b-l-u-r/index.md) | [androidJvm]<br>[BLUR](-b-l-u-r/index.md) |
| [NO_EFFECT](-n-o_-e-f-f-e-c-t/index.md) | [androidJvm]<br>[NO_EFFECT](-n-o_-e-f-f-e-c-t/index.md) |

## Companion properties

| Name | Summary |
|---|---|
| [entries](entries.md) | [androidJvm]<br>val [entries](entries.md): [EnumEntries](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.enums/-enum-entries/index.html)&lt;[PipelineMode](index.md)&gt;<br>Returns an immutable [kotlin.enums.EnumEntries](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.enums/-enum-entries/index.html) list containing the constants of this enum type, in the order they're declared. |

## Companion functions

| Name | Summary |
|---|---|
| [valueOf](value-of.md) | [androidJvm]<br>fun [valueOf](value-of.md)(value: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)): [PipelineMode](index.md)<br>Returns the enum constant of this type with the specified name. The string must match exactly an identifier used to declare an enum constant in this type. (Extraneous whitespace characters are not permitted.) |
| [values](values.md) | [androidJvm]<br>fun [values](values.md)(): [Array](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-array/index.html)&lt;[PipelineMode](index.md)&gt;<br>Returns an array containing the constants of this enum type, in the order they're declared. |

## Properties

| Name | Summary |
|---|---|
| [code](code.md) | [androidJvm]<br>val [code](code.md): [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html) |
| `name` | [androidJvm]<br>val `name`: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html) |
| `ordinal` | [androidJvm]<br>val `ordinal`: [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html) |