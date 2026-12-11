// port-lint: tests os_type.rs
package io.github.kotlinmania.osinfo.ostype

public class OsTypeInlineTests {
    @kotlin.test.Test
    public fun default() {
        check(Type.Unknown == Type.default())
    }

    @kotlin.test.Test
    public fun display() {
        val data = listOf(Pair(Type.Aix, "AIX"), Pair(Type.AlmaLinux, "AlmaLinux"), Pair(Type.Alpaquita, "Alpaquita Linux"), Pair(Type.Alpine, "Alpine Linux"), Pair(Type.ALTLinux, "ALT Linux"), Pair(Type.Amazon, "Amazon Linux AMI"), Pair(Type.Android, "Android"), Pair(Type.Aosc, "AOSC OS"), Pair(Type.Arch, "Arch Linux"), Pair(Type.Artix, "Artix Linux"), Pair(Type.Bluefin, "Bluefin"), Pair(Type.CachyOS, "CachyOS Linux"), Pair(Type.CentOS, "CentOS"), Pair(Type.Cygwin, "Cygwin"), Pair(Type.Debian, "Debian"), Pair(Type.DragonFly, "DragonFly BSD"), Pair(Type.Elementary, "Elementary OS"), Pair(Type.Emscripten, "Emscripten"), Pair(Type.EndeavourOS, "EndeavourOS"), Pair(Type.Fedora, "Fedora"), Pair(Type.FreeBSD, "FreeBSD"), Pair(Type.Garuda, "Garuda Linux"), Pair(Type.Gentoo, "Gentoo Linux"), Pair(Type.HardenedBSD, "HardenedBSD"), Pair(Type.Illumos, "illumos"), Pair(Type.InstantOS, "instantOS"), Pair(Type.Ios, "iOS"), Pair(Type.Kali, "Kali Linux"), Pair(Type.Linux, "Linux"), Pair(Type.Mabox, "Mabox"), Pair(Type.Macos, "Mac OS"), Pair(Type.Manjaro, "Manjaro"), Pair(Type.Mariner, "Mariner"), Pair(Type.MidnightBSD, "Midnight BSD"), Pair(Type.Mint, "Linux Mint"), Pair(Type.NetBSD, "NetBSD"), Pair(Type.NixOS, "NixOS"), Pair(Type.Nobara, "Nobara Linux"), Pair(Type.OpenCloudOS, "OpenCloudOS"), Pair(Type.OpenBSD, "OpenBSD"), Pair(Type.OpenEuler, "EulerOS"), Pair(Type.OpenSuse, "openSUSE"), Pair(Type.OracleLinux, "Oracle Linux"), Pair(Type.PikaOS, "PikaOS"), Pair(Type.Pop, "Pop!_OS"), Pair(Type.Raspbian, "Raspberry Pi OS"), Pair(Type.Redhat, "Red Hat Linux"), Pair(Type.RedHatEnterprise, "Red Hat Enterprise Linux"), Pair(Type.Redox, "Redox"), Pair(Type.RockyLinux, "Rocky Linux"), Pair(Type.Solus, "Solus"), Pair(Type.Suse, "SUSE Linux Enterprise Server"), Pair(Type.Ubuntu, "Ubuntu"), Pair(Type.Ultramarine, "Ultramarine Linux"), Pair(Type.Unknown, "Unknown"), Pair(Type.Uos, "UOS"), Pair(Type.Void, "Void Linux"), Pair(Type.Zorin, "Zorin OS"), Pair(Type.Windows, "Windows"))
        for ((t, expected) in data) {
            check(t.toString() == expected)
        }
    }
}
