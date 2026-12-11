// port-lint: source bitness.rs
package io.github.kotlinmania.osinfo.bitness

import io.github.kotlinmania.rustlang.core.result.Result

/**
 * Operating system architecture in terms of how many bits compose the basic values it can deal with.
 */
public sealed class Bitness {
    /**
     * Unknown bitness (unable to determine).
     */
    public data object Unknown : Bitness()
    /**
     * 32-bit.
     */
    public data object X32 : Bitness()
    /**
     * 64-bit.
     */
    public data object X64 : Bitness()

    public fun rustEquals(other: Bitness): Boolean = this == other

    private fun kmDiscriminant(): Int =
        when (this) {
        Unknown -> 0
        X32 -> 1
        X64 -> 2
        }

    public fun toByte(): Byte = kmDiscriminant().toByte()

    public fun toUByte(): UByte = kmDiscriminant().toUByte()

    public fun toShort(): Short = kmDiscriminant().toShort()

    public fun toUShort(): UShort = kmDiscriminant().toUShort()

    public fun toInt(): Int = kmDiscriminant()

    public fun toUInt(): UInt = kmDiscriminant().toUInt()

    public fun toLong(): Long = kmDiscriminant().toLong()

    public fun toULong(): ULong = kmDiscriminant().toULong()

    public open fun fmt(f: Formatter) {
        when (this) {
            Bitness.Unknown -> f.append("unknown bitness")
            Bitness.X32 -> f.append("32-bit")
            Bitness.X64 -> f.append("64-bit")
        }
    }
}

public fun get(): Bitness =
    run {
        val matchVal = Command.new("getconf").arg("LONG_BIT").output()
        when {
            matchVal is Result.Ok<*, *> && matchVal.okValue().stdout == "32\n".encodeToByteArray() -> {
                val okValueVal = matchVal.okValue()
                val stdout = okValueVal.stdout
                Bitness.X32
            }
            matchVal is Result.Ok<*, *> && matchVal.okValue().stdout == "64\n".encodeToByteArray() -> {
                val okValueVal1 = matchVal.okValue()
                val stdout1 = okValueVal1.stdout
                Bitness.X64
            }
            else -> Bitness.Unknown
        }
    }
