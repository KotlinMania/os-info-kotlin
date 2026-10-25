# Bitness Serde candidate — declaration scoped

The exact input is os_info 3.14.0 src/bitness.rs; the selected enum spans UTF-16 offsets 362..822. Feature serde is on and schemars is off. The original Cargo.toml imports optional serde 1 with derive enabled and activates it by default; it does not import serde_json.

The hand port uses Kotlinx Serialization's @Serializable annotation. The generated codec instead calls the Serde Serializer/Deserializer protocol required by the Rust derives. Variant names and ordinal wire indices are Unknown/0, X32/1 and X64/2. All four declaration/variant comments are retained and their structural moves recorded in comment-moves.tsv.

The plain comparison.diff is intentionally a component comparison: generated.kt supplies the selected Serialize/Deserialize implementations, not another copy of the complete Bitness.kt. It must not be used to delete the existing Display/platform/schema implementation. The complete input is retained in input.rs; other source items and derives are not translated by this command.

codec-validation.json records 24 Rust/Kotlin protocol observations across this enum and rename/alias/discriminant/invalid-input fixtures. Raw output compiled unchanged with explicit nominal enum test bindings. Its test namespace was generated; this candidate uses the os-info namespace. This is not whole-port compilation or production adoption. The existing production file is untouched.

Adoption needs the generated codec integrated with Bitness's Serialize/Deserialize surfaces and the Kotlinx annotation removed, then production compilation/tests. Local os-info dependencies currently lack libc and requested log 0.1.5. Platform command behavior, schema support, Version and Info are separate source-faithfulness obligations.
