package io.github.kotlinmania.osinfo.linux

import io.github.kotlinmania.osinfo.ostype.Type

public class LinuxInlineTests {
    @kotlin.test.Test
    public fun osType() {
        val version = currentPlatform()
        when (val matchVal = version.osType()) {
            Type.AlmaLinux, Type.Alpaquita, Type.Alpine, Type.ALTLinux, Type.Amazon, Type.Aosc, Type.Arch, Type.Artix, Type.Bluefin, Type.CachyOS, Type.CentOS, Type.Debian, Type.Elementary, Type.EndeavourOS, Type.Fedora, Type.Garuda, Type.Gentoo, Type.Kali, Type.Linux, Type.Mabox, Type.Manjaro, Type.Mariner, Type.NixOS, Type.Nobara, Type.Uos, Type.OpenCloudOS, Type.OpenEuler, Type.OpenSuse, Type.OracleLinux, Type.PikaOS, Type.Pop, Type.Raspbian, Type.Redhat, Type.RedHatEnterprise, Type.RockyLinux, Type.Solus, Type.Suse, Type.Ubuntu, Type.Ultramarine, Type.Void, Type.Zorin, Type.Mint -> Unit
            else -> {
                val osType = matchVal
                error("Unexpected OS type: $osType")
            }
        }
    }
}
