//[tsvb](../../../index.md)/[com.effectssdk.tsvb.pipeline](../index.md)/[SegmentationMode](index.md)

# SegmentationMode

[androidJvm]\
enum class [SegmentationMode](index.md) : [Enum](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-enum/index.html)&lt;[SegmentationMode](index.md)&gt;

Controls whether camera processing compensates for changes in device orientation relative to the display. [AUTO](-a-u-t-o/index.md) enables that compensation and device orientation callbacks.

[PORTRAIT](-p-o-r-t-r-a-i-t/index.md) and [LANDSCAPE](-l-a-n-d-s-c-a-p-e/index.md) are compatibility settings that both turn off sensor-based compensation and orientation callbacks. The native engine selects a segmentation model based on the dimensions of the frame it receives. Supply upright frames to [ImagePipeline](../-image-pipeline/index.md) in all modes.

## Entries

| | |
|---|---|
| [AUTO](-a-u-t-o/index.md) | [androidJvm]<br>[AUTO](-a-u-t-o/index.md) |
| [PORTRAIT](-p-o-r-t-r-a-i-t/index.md) | [androidJvm]<br>[PORTRAIT](-p-o-r-t-r-a-i-t/index.md) |
| [LANDSCAPE](-l-a-n-d-s-c-a-p-e/index.md) | [androidJvm]<br>[LANDSCAPE](-l-a-n-d-s-c-a-p-e/index.md) |

## Companion properties

| Name | Summary |
|---|---|
| [entries](entries.md) | [androidJvm]<br>val [entries](entries.md): [EnumEntries](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.enums/-enum-entries/index.html)&lt;[SegmentationMode](index.md)&gt;<br>Returns an immutable [kotlin.enums.EnumEntries](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.enums/-enum-entries/index.html) list containing the constants of this enum type, in the order they're declared. |

## Companion functions

| Name | Summary |
|---|---|
| [valueOf](value-of.md) | [androidJvm]<br>fun [valueOf](value-of.md)(value: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)): [SegmentationMode](index.md)<br>Returns the enum constant of this type with the specified name. The string must match exactly an identifier used to declare an enum constant in this type. (Extraneous whitespace characters are not permitted.) |
| [values](values.md) | [androidJvm]<br>fun [values](values.md)(): [Array](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-array/index.html)&lt;[SegmentationMode](index.md)&gt;<br>Returns an array containing the constants of this enum type, in the order they're declared. |

## Properties

| Name | Summary |
|---|---|
| `name` | [androidJvm]<br>val `name`: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html) |
| `ordinal` | [androidJvm]<br>val `ordinal`: [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html) |