// port-lint: tests info.rs
package io.github.kotlinmania.osinfo.info

import io.github.kotlinmania.osinfo.bitness.Bitness
import io.github.kotlinmania.osinfo.ostype.Type
import io.github.kotlinmania.osinfo.version.Version

public class InfoInlineTests {
    @kotlin.test.Test
    public fun unknown() {
        val info = Info.unknown()
        check(Type.Unknown == info.osType())
        check(Version.Unknown == info.version())
        check(null == info.edition())
        check(null == info.codename())
        check(Bitness.Unknown == info.bitness())
        check(null == info.architecture())
    }

    @kotlin.test.Test
    public fun withType() {
        val types = listOf(Type.Aix, Type.Redox, Type.Alpaquita, Type.Alpine, Type.ALTLinux, Type.Amazon, Type.Android, Type.Aosc, Type.Arch, Type.Artix, Type.Bluefin, Type.CachyOS, Type.CentOS, Type.Debian, Type.Emscripten, Type.EndeavourOS, Type.Fedora, Type.Gentoo, Type.Linux, Type.Macos, Type.Manjaro, Type.Mariner, Type.NixOS, Type.Nobara, Type.Uos, Type.OpenCloudOS, Type.OpenEuler, Type.OpenSuse, Type.OracleLinux, Type.PikaOS, Type.Pop, Type.Redhat, Type.RedHatEnterprise, Type.Redox, Type.Solus, Type.Suse, Type.Ubuntu, Type.Ultramarine, Type.Void, Type.Mint, Type.Unknown, Type.Windows)
        for (t in types) {
            val info = Info.withType(t)
            check(t == info.osType())
        }
    }

    @kotlin.test.Test
    public fun default() {
        check(Info.default() == Info.unknown())
    }

    @kotlin.test.Test
    public fun display() {
        val data = listOf(Pair(Info.unknown(), "Unknown [unknown bitness]"), Pair(Unit.copy(osType = Type.Redox), "Redox [unknown bitness]"), Pair(Unit.copy(osType = Type.Linux, version = Version.Semantic(2, 3, 4)), "Linux 2.3.4 [unknown bitness]"), Pair(Unit.copy(osType = Type.Aosc, version = Version.Semantic(12, 1, 3)), "AOSC OS 12.1.3 [unknown bitness]"), Pair(Unit.copy(osType = Type.Arch, version = Version.Rolling(null)), "Arch Linux Rolling Release [unknown bitness]"), Pair(Unit.copy(osType = Type.Artix, version = Version.Rolling(null)), "Artix Linux Rolling Release [unknown bitness]"), Pair(Unit.copy(osType = Type.Manjaro, version = Version.Rolling("2020.05.24".toOwned())), "Manjaro Rolling Release (2020.05.24) [unknown bitness]"), Pair(Unit.copy(osType = Type.Windows, version = Version.Custom("Special Version".toOwned())), "Windows Special Version [unknown bitness]"), Pair(Unit.copy(bitness = Bitness.X32), "Unknown [32-bit]"), Pair(Unit.copy(bitness = Bitness.X64), "Unknown [64-bit]"), Pair(Info(osType = Type.Macos, version = Version.Semantic(10, 2, 0), edition = "edition".toOwned(), codename = "codename".toOwned(), bitness = Bitness.X64, architecture = "architecture".toOwned()), "Mac OS 10.2.0 (edition) (codename) [64-bit]"))
        for ((info, expected) in data) {
            check(expected == info.toString())
        }
    }
}
