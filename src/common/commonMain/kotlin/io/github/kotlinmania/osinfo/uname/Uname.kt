// port-lint: source uname.rs
package io.github.kotlinmania.osinfo.uname

import io.github.kotlinmania.rustlang.core.result.Result

public sealed class UnameField {
    public data object Sysname : UnameField()
    public data object Release : UnameField()
    public data object Version : UnameField()
    public data object Machine : UnameField()
    public data object Nodename : UnameField()
    public data object OperatingSystem : UnameField()

    public fun rustEquals(other: UnameField): Boolean = this == other

    private fun kmDiscriminant(): Int =
        when (this) {
        Sysname -> 0
        Release -> 1
        Version -> 2
        Machine -> 3
        Nodename -> 4
        OperatingSystem -> 5
        }

    public fun toByte(): Byte = kmDiscriminant().toByte()

    public fun toUByte(): UByte = kmDiscriminant().toUByte()

    public fun toShort(): Short = kmDiscriminant().toShort()

    public fun toUShort(): UShort = kmDiscriminant().toUShort()

    public fun toInt(): Int = kmDiscriminant()

    public fun toUInt(): UInt = kmDiscriminant().toUInt()

    public fun toLong(): Long = kmDiscriminant().toLong()

    public fun toULong(): ULong = kmDiscriminant().toULong()

    public open fun cliArgName(): String =
        when (this) {
            UnameField.Sysname -> "-s"
            UnameField.Release -> "-r"
            UnameField.Version -> "-v"
            UnameField.Machine -> "-m"
            UnameField.Nodename -> "-n"
            UnameField.OperatingSystem -> "-o"
        }

    public open fun supportsUnameSyscall(): Boolean = this != UnameField.OperatingSystem

    public open fun getFromSyscall(): String? {
        if (!this.supportsUnameSyscall()) {
            return null
        }
        val utsname1 =
            run {
                val matchVal = nixUname()
                when (matchVal) { is Result.Ok<*, *> -> {
                    val utsname = matchVal.okValue()
                    utsname
                }; is Result.Err<*, *> -> {
                    val e = matchVal.errValue()
                    error("Failed to invoke native uname: {e:?}")
                    return null
                } }
            }
        val valOs =
            when (this) {
                UnameField.Sysname -> utsname1.sysname()
                UnameField.Release -> utsname1.release()
                UnameField.Version -> utsname1.version()
                UnameField.Machine -> utsname1.machine()
                UnameField.Nodename -> utsname1.nodename()
                UnameField.OperatingSystem -> { return null }
            }
        val value = valOs.toStr()
        if (value == null) {
            error("Failed to convert uname value to string: {val_os:?}")
            return null
        }
        return value.map(String::from)
    }
}

public fun uname(field: UnameField): String? = (field.getFromSyscall() ?: unameCli(field.cliArgName()))

public fun unameCli(arg: String): String? =
    Command.new("uname").arg(arg).output().mapErr({ e ->
        error("Failed to invoke 'uname {}': {:?}", arg, e)
    }).ok()?.let({ out ->
        if (out.status.success()) {
            String.fromUtf8Lossy(out.stdout).trimEnd().toOwned()
        } else {
            error("'uname {}' failed with status: {:?}", arg, out.status)
            null
        }
    })
