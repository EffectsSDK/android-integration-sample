//[tsvb](../../../index.md)/[com.effectssdk.tsvb.pipeline](../index.md)/[BasePipeline](index.md)/[setBeautificationLevel](set-beautification-level.md)

# setBeautificationLevel

[androidJvm]\
abstract fun [setBeautificationLevel](set-beautification-level.md)(level: [Float](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-float/index.html))

Set the level of beautification: 0 leaves the frame untouched, 1 is the maximum smoothing. Kept while beautification is disabled.

#### Parameters

androidJvm

| | |
|---|---|
| level | -     beautification level, clamped into 0..1; a non-finite value is ignored. Default 0.48. |