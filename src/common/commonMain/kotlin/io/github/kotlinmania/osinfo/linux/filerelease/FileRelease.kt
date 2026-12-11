// port-lint: source linux/file_release.rs
package io.github.kotlinmania.osinfo.linux.filerelease

import io.github.kotlinmania.osinfo.bitness.Bitness
import io.github.kotlinmania.osinfo.info.Info
import io.github.kotlinmania.osinfo.matcher.Matcher
import io.github.kotlinmania.osinfo.ostype.Type
import io.github.kotlinmania.osinfo.version.Version
import io.github.kotlinmania.rustlang.core.fmt.DebugStruct
import io.github.kotlinmania.rustlang.core.result.Result

public fun interface ReleaseInfoOsTypeCallback {
    public operator fun invoke(arg0: String): Type?
}

public fun interface ReleaseInfoVersionCallback {
    public operator fun invoke(arg0: String): Version?
}

public fun get(): Info? = retrieve(DISTRIBUTIONS, "/")

public fun retrieve(distributions: List<ReleaseInfo>, root: String): Info? {
    for (releaseInfo in distributions) {
        val path = Path.new(root).join(releaseInfo.path)
        if (!path.exists()) {
            trace("Path '{}' doesn't exist", releaseInfo.path)
            continue
        }
        var file =
            run {
                val matchVal = File.open(path)
                when (matchVal) { is Result.Ok<*, *> -> {
                    val value = matchVal.okValue()
                    value
                }; is Result.Err<*, *> -> {
                    val e = matchVal.errValue()
                    warn("Unable to open {:?} file: {:?}", path, e)
                    continue
                } }
            }
        val fileContent = ""
        when (val matchVal1 = file.readToString(fileContent)) {
            is Result.Err<*, *> -> {
                val e1 = matchVal1.errValue()
                warn("Unable to read {:?} file: {:?}", path, e1)
                continue
            }
            else -> {}
        }
        val osType = (releaseInfo.osType)(fileContent)
        // If osType is indeterminate, try the next releaseInfo
        if (osType == null) {
            continue
        }
        val version = (releaseInfo.version)(fileContent)
        return Info.default().copy(osType = osType.unwrap(), version = version.unwrapOr(Version.Unknown), bitness = Bitness.Unknown)
    }
    // Failed to determine os info
    return null
}

/**
 * Struct containing information on how to parse distribution info from a release file.
 */
public open class ReleaseInfo(
    /**
     * Relative path to the release file this struct corresponds to from root.
     */
    public var path: String,
    /**
     * A closure that determines the os type from the release file contents.
     */
    public var osType: ReleaseInfoOsTypeCallback,
    /**
     * A closure that determines the os version from the release file contents.
     */
    public var version: ReleaseInfoVersionCallback,
) {
    public open fun clone(): ReleaseInfo = ReleaseInfo(path, osType, version)

    public open fun fmt(f: StringBuilder) {
        DebugStruct(f, "ReleaseInfo").field("path", this.path).field("os_type", (((this.osType as Any?) as ReleaseInfoOsTypeCallback))).field("version", (((this.version as Any?) as ReleaseInfoVersionCallback))).finish()
    }

    public companion object
}

/**
 * List of all supported distributions and the information on how to parse their version from the
 * release file.
 */
public var DISTRIBUTIONS: List<ReleaseInfo> =
    listOf(ReleaseInfo(path = "etc/os-release", osType = { release ->
        (Matcher.KeyValue(key = "ID").indexOf(release).takeIf { it >= 0 })?.let({ id -> when (id) {
            // os-release information collected from
            // https://github.com/chef/osRelease
            "almalinux" -> Type.AlmaLinux
            "alpaquita" -> Type.Alpaquita
            "alpine" -> Type.Alpine
            "altlinux" -> Type.ALTLinux
            "amzn" -> Type.Amazon
            // "antergos" => Antergos
            "aosc" -> Type.Aosc
            "arch" -> Type.Arch
            "archarm" -> Type.Arch
            "artix" -> Type.Artix
            "bluefin" -> Type.Bluefin
            "cachyos" -> Type.CachyOS
            "centos" -> Type.CentOS
            // "clear-linux-os" => ClearLinuxOS
            // "clearos" => ClearOS
            // "coreos"
            // "cumulus-linux" => Cumulus
            "debian" -> {
                // Check if it's actually Raspberry Pi OS
                if (Path.new("/etc/rpi-issue").exists()) {
                    Type.Raspbian
                } else {
                    Type.Debian
                }
            }
            // "devuan" => Devuan
            "elementary" -> Type.Elementary
            "fedora" -> Type.Fedora
            // "gentoo" => Gentoo
            "instantos" -> Type.InstantOS
            // "iosXr" => iosXr
            "kali" -> Type.Kali
            // "mageia" => Mageia
            // "manjaro" => Manjaro
            "manjaro-arm" -> Type.Manjaro
            "linuxmint" -> Type.Mint
            "mariner" -> Type.Mariner
            // "nexus" => Nexus
            "nixos" -> Type.NixOS
            "nobara" -> Type.Nobara
            "Uos" -> Type.Uos
            "opencloudos" -> Type.OpenCloudOS
            "openEuler" -> Type.OpenEuler
            "ol" -> Type.OracleLinux
            "opensuse" -> Type.OpenSuse
            "opensuse-leap" -> Type.OpenSuse
            "opensuse-microos" -> Type.OpenSuse
            "opensuse-tumbleweed" -> Type.OpenSuse
            "pika" -> Type.PikaOS
            // "rancheros" => RancherOS
            // "raspbian" => Raspbian
            // note XBian also uses "raspbian"
            "rhel" -> Type.RedHatEnterprise
            "rocky" -> Type.RockyLinux
            // "sabayon" => Sabayon
            // "scientific" => Scientific
            // "slackware" => Slackware
            "sled" -> Type.Suse
            // SUSE desktop
            "sles" -> Type.Suse
            "sles_sap" -> Type.Suse
            // SUSE SAP
            "ubuntu" -> Type.Ubuntu
            "ultramarine" -> Type.Ultramarine
            // "virtuozzo" => Virtuozzo
            "void" -> Type.Void
            "zorin" -> Type.Zorin
            // "XCP-ng" => xcp-ng
            // "xenenterprise" => xcp-ng
            // "xenserver" => xcp-ng
            else -> null
        } })
    }, version = { release ->
        (Matcher.KeyValue(key = "VERSION_ID").indexOf(release).takeIf { it >= 0 })?.let(Version::fromString)
    }), ReleaseInfo(path = "etc/mariner-release", osType = { Type.Mariner }, version = { release ->
        (Matcher.PrefixedVersion(prefix = "CBL-Mariner").indexOf(release).takeIf { it >= 0 })?.let(Version::fromString)
    }), ReleaseInfo(path = "etc/centos-release", osType = { Type.CentOS }, version = { release ->
        (Matcher.PrefixedVersion(prefix = "release").indexOf(release).takeIf { it >= 0 })?.let(Version::fromString)
    }), ReleaseInfo(path = "etc/fedora-release", osType = { Type.Fedora }, version = { release ->
        (Matcher.PrefixedVersion(prefix = "release").indexOf(release).takeIf { it >= 0 })?.let(Version::fromString)
    }), ReleaseInfo(path = "etc/alpine-release", osType = { Type.Alpine }, version = { release -> (Matcher.AllTrimmed.indexOf(release).takeIf { it >= 0 })?.let(Version::fromString) }), ReleaseInfo(path = "etc/redhat-release", osType = { Type.RedHatEnterprise }, version = { release ->
        (Matcher.PrefixedVersion(prefix = "release").indexOf(release).takeIf { it >= 0 })?.let(Version::fromString)
    }))
