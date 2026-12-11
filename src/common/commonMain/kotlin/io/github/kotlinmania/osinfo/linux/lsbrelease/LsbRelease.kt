// port-lint: source linux/lsb_release.rs
package io.github.kotlinmania.osinfo.linux.lsbrelease

import io.github.kotlinmania.osinfo.info.Info
import io.github.kotlinmania.osinfo.matcher.Matcher
import io.github.kotlinmania.osinfo.ostype.Type
import io.github.kotlinmania.osinfo.version.Version
import io.github.kotlinmania.rustlang.core.result.Result

public fun get(): Info? {
    val release = (retrieve() ?: return null)
    val version =
        run {
            val matchVal = release.version
            when {
                matchVal != null && matchVal == "rolling" -> Version.Rolling(null)
                matchVal != null -> {
                    val v = matchVal
                    Version.fromString(v.toOwned())
                }
                else -> Version.Unknown
            }
        }
    val osType =
        when (val matchVal1 = release.distribution?.let({ it.asRef() })) {
            "Alpaquita" -> Type.Alpaquita
            "ALT Linux" -> Type.ALTLinux
            "Amazon" -> Type.Amazon
            "AmazonAMI" -> Type.Amazon
            "AOSC" -> Type.Aosc
            "Arch" -> Type.Arch
            "Artix" -> Type.Artix
            "Bluefin" -> Type.Bluefin
            "cachyos" -> Type.CachyOS
            "CentOS" -> Type.CentOS
            "Debian" -> {
                // Check if it's actually Raspberry Pi OS
                if (Path.new("/etc/rpi-issue").exists()) {
                    Type.Raspbian
                } else {
                    Type.Debian
                }
            }
            "Elementary" -> Type.Elementary
            "EndeavourOS" -> Type.EndeavourOS
            "Fedora" -> Type.Fedora
            "Fedora Linux" -> Type.Fedora
            "Garuda" -> Type.Garuda
            "Gentoo" -> Type.Gentoo
            "Kali" -> Type.Kali
            "Linuxmint" -> Type.Mint
            "MaboxLinux" -> Type.Mabox
            "ManjaroLinux" -> Type.Manjaro
            "Manjaro-ARM" -> Type.Manjaro
            "Mariner" -> Type.Mariner
            "NixOS" -> Type.NixOS
            "NobaraLinux" -> Type.Nobara
            "Uos" -> Type.Uos
            "OpenCloudOS" -> Type.OpenCloudOS
            "openEuler" -> Type.OpenEuler
            "openSUSE" -> Type.OpenSuse
            "OracleServer" -> Type.OracleLinux
            "Pika" -> Type.PikaOS
            "Pop" -> Type.Pop
            "Raspbian" -> Type.Raspbian
            "RedHatEnterprise" -> Type.RedHatEnterprise
            "RedHatEnterpriseServer" -> Type.RedHatEnterprise
            "Solus" -> Type.Solus
            "SUSE" -> Type.Suse
            "Ubuntu" -> Type.Ubuntu
            "UltramarineLinux" -> Type.Ultramarine
            "VoidLinux" -> Type.Void
            "Zorin" -> Type.Zorin
            // Return None here so fileRelease.get is then used.
            else -> { return null }
        }
    return Info.default().copy(osType = osType, version = version, codename = release.codename)
}

public open class LsbRelease(
    public var distribution: String?,
    public var version: String?,
    public var codename: String?,
) {
    public companion object
}

public fun retrieve(): LsbRelease? =
    run {
        val matchVal = Command.new("lsb_release").arg("-a").output()
        when (matchVal) { is Result.Ok<*, *> -> {
            val output = matchVal.okValue()
            trace("lsb_release command returned {:?}", output)
            parse(String.fromUtf8Lossy(output.stdout))
        }; is Result.Err<*, *> -> {
            val e = matchVal.errValue()
            debug("lsb_release command failed with {:?}", e)
            null
        } }
    }

public fun parse(output: String): LsbRelease {
    trace("Trying to parse {:?}", output)
    val distribution = Matcher.PrefixedWord(prefix = "Distributor ID:").indexOf(output).takeIf { it >= 0 }
    val codename = Matcher.PrefixedWord(prefix = "Codename:").indexOf(output).takeIf { it >= 0 }.filter({ c -> c != "n/a" })
    val version = Matcher.PrefixedVersion(prefix = "Release:").indexOf(output).takeIf { it >= 0 }
    trace("Parsed as '{:?}' distribution and '{:?}' version", distribution, version)
    return LsbRelease(distribution = distribution, version = version, codename = codename)
}
