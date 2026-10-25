package `io`.`github`.`kotlinmania`.`osinfo`

import io.github.kotlinmania.serde.SerdeResult
import io.github.kotlinmania.serde.SerdeError
import io.github.kotlinmania.serdecore.ser.Serialize
import io.github.kotlinmania.serdecore.ser.Serializer
import io.github.kotlinmania.serdecore.de.*

/// Operating system architecture in terms of how many bits compose the basic values it can deal with.
public object `BitnessSerde` : Deserialize<`Bitness`> {
    fun value(value: `Bitness`): Serialize = object : Serialize {
        override fun <Ok> serialize(serializer: Serializer<Ok>): SerdeResult<Ok> = `BitnessSerde`.serialize(value, serializer)
    }

    fun <Ok> serialize(value: `Bitness`, serializer: Serializer<Ok>): SerdeResult<Ok> = when (value) {
        /// Unknown bitness (unable to determine).
        `Bitness`.`Unknown` -> serializer.serializeUnitVariant("Bitness", 0u, "Unknown")
        /// 32-bit.
        `Bitness`.`X32` -> serializer.serializeUnitVariant("Bitness", 1u, "X32")
        /// 64-bit.
        `Bitness`.`X64` -> serializer.serializeUnitVariant("Bitness", 2u, "X64")
    }

    private val variants = listOf("Unknown", "X32", "X64")

    override fun <D : Deserializer> deserialize(deserializer: D): SerdeResult<`Bitness`> =
        deserializer.deserializeEnum("Bitness", variants, object : Visitor<`Bitness`> {
            override fun expecting(): String = "enum Bitness"
            override fun <A : EnumAccess> visitEnum(access: A): SerdeResult<`Bitness`> =
                access.variantSeed(VariantSeed).flatMap { (value, payload) -> payload.unitVariant().map { value } }
        })

    private object VariantSeed : DeserializeSeed<`Bitness`> {
        override fun <D : Deserializer> deserialize(deserializer: D): SerdeResult<`Bitness`> =
            deserializer.deserializeIdentifier(IdentifierVisitor)
    }

    private object IdentifierVisitor : Visitor<`Bitness`> {
        override fun expecting(): String = "variant identifier"
        override fun visitStr(v: String): SerdeResult<`Bitness`> = when (v) {
            "Unknown" -> SerdeResult.success(`Bitness`.`Unknown`)
            "X32" -> SerdeResult.success(`Bitness`.`X32`)
            "X64" -> SerdeResult.success(`Bitness`.`X64`)
            else -> SerdeResult.failure(SerdeError.unknownVariant(v, variants))
        }

        override fun visitBytes(v: ByteArray): SerdeResult<`Bitness`> = when {
            v.contentEquals("Unknown".encodeToByteArray()) -> SerdeResult.success(`Bitness`.`Unknown`)
            v.contentEquals("X32".encodeToByteArray()) -> SerdeResult.success(`Bitness`.`X32`)
            v.contentEquals("X64".encodeToByteArray()) -> SerdeResult.success(`Bitness`.`X64`)
            else -> SerdeResult.failure(SerdeError.unknownVariant(v.decodeToString(), variants))
        }

        override fun visitU64(v: ULong): SerdeResult<`Bitness`> = when (v) {
            0uL -> SerdeResult.success(`Bitness`.`Unknown`)
            1uL -> SerdeResult.success(`Bitness`.`X32`)
            2uL -> SerdeResult.success(`Bitness`.`X64`)
            else -> SerdeResult.failure(SerdeError.invalidValue(Unexpected.Unsigned(v), object : Expected {
                override fun expecting(): String = "variant index 0 <= i < 3"
            }))
        }
    }
}
