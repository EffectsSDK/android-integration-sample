//[tsvb](../../../index.md)/[com.effectssdk.tsvb.pipeline](../index.md)/[ColorCorrectionMode](index.md)

# ColorCorrectionMode

[androidJvm]\
enum class [~~ColorCorrectionMode~~](index.md) : [Enum](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-enum/index.html)&lt;[ColorCorrectionMode](index.md)&gt; ---

### Deprecated

The color effects are enabled one by one: see BasePipeline.enableColorCorrection(), enableLowLightAdjustment(), enableNoiseSuppression().

---

Available options for color correction.

[NO_FILTER_MODE](-n-o_-f-i-l-t-e-r_-m-o-d-e/index.md) - disable color correction. [COLOR_CORRECTION_MODE](-c-o-l-o-r_-c-o-r-r-e-c-t-i-o-n_-m-o-d-e/index.md) - improve colors automatically: white balance, exposure and local contrast. Tuned with [BasePipeline.setColorCorrectionConfig](../-base-pipeline/set-color-correction-config.md). [COLOR_GRADING_MODE](-c-o-l-o-r_-g-r-a-d-i-n-g_-m-o-d-e/index.md) - change colors using the reference image supplied to the factory. [PRESET_MODE](-p-r-e-s-e-t_-m-o-d-e/index.md) - configure a LUT after creation with [BasePipeline.enableColorCorrectionWithLutData](../-base-pipeline/enable-color-correction-with-lut-data.md) or [BasePipeline.enableColorCorrectionWithLutFile](../-base-pipeline/enable-color-correction-with-lut-file.md). [LOW_LIGHT_MODE](-l-o-w_-l-i-g-h-t_-m-o-d-e/index.md) - make the image lighter in low light. Tuned with [BasePipeline.setLowLightAdjustmentPower](../-base-pipeline/set-low-light-adjustment-power.md).

## Entries

| | |
|---|---|
| [NO_FILTER_MODE](-n-o_-f-i-l-t-e-r_-m-o-d-e/index.md) | [androidJvm]<br>[NO_FILTER_MODE](-n-o_-f-i-l-t-e-r_-m-o-d-e/index.md) |
| [COLOR_CORRECTION_MODE](-c-o-l-o-r_-c-o-r-r-e-c-t-i-o-n_-m-o-d-e/index.md) | [androidJvm]<br>[COLOR_CORRECTION_MODE](-c-o-l-o-r_-c-o-r-r-e-c-t-i-o-n_-m-o-d-e/index.md) |
| [COLOR_GRADING_MODE](-c-o-l-o-r_-g-r-a-d-i-n-g_-m-o-d-e/index.md) | [androidJvm]<br>[COLOR_GRADING_MODE](-c-o-l-o-r_-g-r-a-d-i-n-g_-m-o-d-e/index.md) |
| [PRESET_MODE](-p-r-e-s-e-t_-m-o-d-e/index.md) | [androidJvm]<br>[PRESET_MODE](-p-r-e-s-e-t_-m-o-d-e/index.md) |
| [LOW_LIGHT_MODE](-l-o-w_-l-i-g-h-t_-m-o-d-e/index.md) | [androidJvm]<br>[LOW_LIGHT_MODE](-l-o-w_-l-i-g-h-t_-m-o-d-e/index.md) |

## Companion properties

| Name | Summary |
|---|---|
| [entries](entries.md) | [androidJvm]<br>val [entries](entries.md): [EnumEntries](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.enums/-enum-entries/index.html)&lt;[ColorCorrectionMode](index.md)&gt;<br>Returns an immutable [kotlin.enums.EnumEntries](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.enums/-enum-entries/index.html) list containing the constants of this enum type, in the order they're declared. |

## Companion functions

| Name | Summary |
|---|---|
| [valueOf](value-of.md) | [androidJvm]<br>fun [valueOf](value-of.md)(value: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)): [ColorCorrectionMode](index.md)<br>Returns the enum constant of this type with the specified name. The string must match exactly an identifier used to declare an enum constant in this type. (Extraneous whitespace characters are not permitted.) |
| [values](values.md) | [androidJvm]<br>fun [values](values.md)(): [Array](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-array/index.html)&lt;[ColorCorrectionMode](index.md)&gt;<br>Returns an array containing the constants of this enum type, in the order they're declared. |

## Properties

| Name | Summary |
|---|---|
| [code](code.md) | [androidJvm]<br>val [code](code.md): [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html) |
| `name` | [androidJvm]<br>val `name`: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html) |
| `ordinal` | [androidJvm]<br>val `ordinal`: [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html) |