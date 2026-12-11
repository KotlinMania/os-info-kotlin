// port-lint: tests linux/file_release.rs
package io.github.kotlinmania.osinfo.linux.filerelease

import io.github.kotlinmania.osinfo.ostype.Type
import io.github.kotlinmania.osinfo.version.Version

public class FileReleaseInlineTests {
    @kotlin.test.Test
    public fun almalinux90Release() {
        val root = "src/linux/tests/AlmaLinux-9.0"
        val info = retrieve(DISTRIBUTIONS, root)!!
        check(info.osType() == Type.AlmaLinux)
        check(info.version == Version.Semantic(9, 0, 0))
        check(info.edition == null)
        check(info.codename == null)
    }

    @kotlin.test.Test
    public fun alpaquitaOsRelease() {
        val root = "src/linux/tests/Alpaquita"
        val info = retrieve(DISTRIBUTIONS, root)!!
        check(info.osType() == Type.Alpaquita)
        check(info.version == Version.Semantic(23, 0, 0))
        check(info.edition == null)
        check(info.codename == null)
    }

    @kotlin.test.Test
    public fun alpine312OsRelease() {
        val root = "src/linux/tests/Alpine_3_12"
        val info = retrieve(DISTRIBUTIONS, root)!!
        check(info.osType() == Type.Alpine)
        check(info.version == Version.Semantic(3, 12, 0))
        check(info.edition == null)
        check(info.codename == null)
    }

    @kotlin.test.Test
    public fun alpineRelease() {
        val root = "src/linux/tests/Alpine"
        val info = retrieve(DISTRIBUTIONS, root)!!
        check(info.osType() == Type.Alpine)
        check(info.version == Version.Custom("A.B.C".toOwned()))
        check(info.edition == null)
        check(info.codename == null)
    }

    @kotlin.test.Test
    public fun altP11OsRelease() {
        val root = "src/linux/tests/ALTLinux_p11"
        val info = retrieve(DISTRIBUTIONS, root)!!
        check(info.osType() == Type.ALTLinux)
        check(info.version == Version.Semantic(11, 0, 0))
        check(info.edition == null)
        check(info.codename == null)
    }

    @kotlin.test.Test
    public fun amazon1OsRelease() {
        val root = "src/linux/tests/Amazon_1"
        val info = retrieve(DISTRIBUTIONS, root)!!
        check(info.osType() == Type.Amazon)
        check(info.version == Version.Semantic(2018, 3, 0))
        check(info.edition == null)
        check(info.codename == null)
    }

    @kotlin.test.Test
    public fun amazon2OsRelease() {
        val root = "src/linux/tests/Amazon_2"
        val info = retrieve(DISTRIBUTIONS, root)!!
        check(info.osType() == Type.Amazon)
        check(info.version == Version.Semantic(2, 0, 0))
        check(info.edition == null)
        check(info.codename == null)
    }

    @kotlin.test.Test
    public fun aoscOsRelease() {
        val root = "src/linux/tests/AOSCOS"
        val info = retrieve(DISTRIBUTIONS, root)!!
        check(info.osType() == Type.Aosc)
        check(info.version == Version.Semantic(12, 1, 3))
        check(info.edition == null)
        check(info.codename == null)
    }

    @kotlin.test.Test
    public fun archOsRelease() {
        val root = "src/linux/tests/Arch"
        val info = retrieve(DISTRIBUTIONS, root)!!
        check(info.osType() == Type.Arch)
        check(info.version == Version.Unknown)
        check(info.edition == null)
        check(info.codename == null)
    }

    @kotlin.test.Test
    public fun archarmOsRelease() {
        val root = "src/linux/tests/ArchARM"
        val info = retrieve(DISTRIBUTIONS, root)!!
        check(info.osType() == Type.Arch)
        check(info.version == Version.Unknown)
        check(info.edition == null)
        check(info.codename == null)
    }

    @kotlin.test.Test
    public fun artixOsRelease() {
        val root = "src/linux/tests/Artix"
        val info = retrieve(DISTRIBUTIONS, root)!!
        check(info.osType() == Type.Artix)
        check(info.version == Version.Unknown)
        check(info.edition == null)
        check(info.codename == null)
    }

    @kotlin.test.Test
    public fun bluefinOsRelease() {
        val root = "src/linux/tests/Bluefin"
        val info = retrieve(DISTRIBUTIONS, root)!!
        check(info.osType() == Type.Bluefin)
        check(info.version == Version.Semantic(41, 0, 0))
        check(info.edition == null)
        check(info.codename == null)
    }

    @kotlin.test.Test
    public fun instantOsRelease() {
        val root = "src/linux/tests/InstantOS"
        val info = retrieve(DISTRIBUTIONS, root)!!
        check(info.osType() == Type.InstantOS)
        check(info.version == Version.Unknown)
        check(info.edition == null)
        check(info.codename == null)
    }

    @kotlin.test.Test
    public fun centos7OsRelease() {
        val root = "src/linux/tests/CentOS_7"
        val info = retrieve(DISTRIBUTIONS, root)!!
        check(info.osType() == Type.CentOS)
        check(info.version == Version.Semantic(7, 0, 0))
        check(info.edition == null)
        check(info.codename == null)
    }

    @kotlin.test.Test
    public fun centosStreamOsRelease() {
        val root = "src/linux/tests/CentOS_Stream"
        val info = retrieve(DISTRIBUTIONS, root)!!
        check(info.osType() == Type.CentOS)
        check(info.version == Version.Semantic(8, 0, 0))
        check(info.edition == null)
        check(info.codename == null)
    }

    @kotlin.test.Test
    public fun centosRelease() {
        val root = "src/linux/tests/CentOS"
        val info = retrieve(DISTRIBUTIONS, root)!!
        check(info.osType() == Type.CentOS)
        check(info.version == Version.Custom("XX".toOwned()))
        check(info.edition == null)
        check(info.codename == null)
    }

    @kotlin.test.Test
    public fun centosReleaseUnknown() {
        val root = "src/linux/tests/CentOS_Unknown"
        val info = retrieve(DISTRIBUTIONS, root)!!
        check(info.osType() == Type.CentOS)
        check(info.version == Version.Unknown)
        check(info.edition == null)
        check(info.codename == null)
    }

    @kotlin.test.Test
    public fun debian11OsRelease() {
        val root = "src/linux/tests/Debian_11"
        val info = retrieve(DISTRIBUTIONS, root)!!
        check(info.osType() == Type.Debian)
        check(info.version == Version.Semantic(11, 0, 0))
        check(info.edition == null)
        check(info.codename == null)
    }

    @kotlin.test.Test
    public fun fedora32OsRelease() {
        val root = "src/linux/tests/Fedora_32"
        val info = retrieve(DISTRIBUTIONS, root)!!
        check(info.osType() == Type.Fedora)
        check(info.version == Version.Semantic(32, 0, 0))
        check(info.edition == null)
        check(info.codename == null)
    }

    @kotlin.test.Test
    public fun fedora35OsRelease() {
        val root = "src/linux/tests/Fedora_35"
        val info = retrieve(DISTRIBUTIONS, root)!!
        check(info.osType() == Type.Fedora)
        check(info.version == Version.Semantic(35, 0, 0))
        check(info.edition == null)
        check(info.codename == null)
    }

    @kotlin.test.Test
    public fun fedoraRelease() {
        val root = "src/linux/tests/Fedora"
        val info = retrieve(DISTRIBUTIONS, root)!!
        check(info.osType() == Type.Fedora)
        check(info.version == Version.Semantic(26, 0, 0))
        check(info.edition == null)
        check(info.codename == null)
    }

    @kotlin.test.Test
    public fun fedoraReleaseUnknown() {
        val root = "src/linux/tests/Fedora_Unknown"
        val info = retrieve(DISTRIBUTIONS, root)!!
        check(info.osType() == Type.Fedora)
        check(info.version == Version.Unknown)
        check(info.edition == null)
        check(info.codename == null)
    }

    @kotlin.test.Test
    public fun kali20232OsRelease() {
        val root = "src/linux/tests/Kali_2023_2"
        val info = retrieve(DISTRIBUTIONS, root)!!
        check(info.osType() == Type.Kali)
        check(info.version == Version.Semantic(2023, 2, 0))
        check(info.edition == null)
        check(info.codename == null)
    }

    @kotlin.test.Test
    public fun manjaroArmRelease() {
        val root = "src/linux/tests/ManjaroArm"
        val info = retrieve(DISTRIBUTIONS, root)!!
        check(info.osType() == Type.Manjaro)
        check(info.version == Version.Unknown)
        check(info.edition == null)
        check(info.codename == null)
    }

    @kotlin.test.Test
    public fun marinerRelease() {
        val root = "src/linux/tests/Mariner"
        val info = retrieve(DISTRIBUTIONS, root)!!
        check(info.osType() == Type.Mariner)
        check(info.version == Version.Semantic(2, 0, 20220210))
        check(info.edition == null)
        check(info.codename == null)
    }

    @kotlin.test.Test
    public fun marinerReleaseUnknown() {
        val root = "src/linux/tests/Mariner_Unknown"
        val info = retrieve(DISTRIBUTIONS, root)!!
        check(info.osType() == Type.Mariner)
        check(info.version == Version.Unknown)
        check(info.edition == null)
        check(info.codename == null)
    }

    @kotlin.test.Test
    public fun mintOsRelease() {
        val root = "src/linux/tests/Mint"
        val info = retrieve(DISTRIBUTIONS, root)!!
        check(info.osType() == Type.Mint)
        check(info.version == Version.Semantic(20, 0, 0))
        check(info.edition == null)
        check(info.codename == null)
    }

    @kotlin.test.Test
    public fun nixosOsRelease() {
        val root = "src/linux/tests/NixOS"
        val info = retrieve(DISTRIBUTIONS, root)!!
        check(info.osType() == Type.NixOS)
        check(info.version == Version.Custom("21.05pre275822.916ee862e87".toString()))
        check(info.edition == null)
        check(info.codename == null)
    }

    @kotlin.test.Test
    public fun nobaraOsRelease() {
        val root = "src/linux/tests/Nobara"
        val info = retrieve(DISTRIBUTIONS, root)!!
        check(info.osType() == Type.Nobara)
        check(info.version == Version.Semantic(39, 0, 0))
        check(info.edition == null)
        check(info.codename == null)
    }

    @kotlin.test.Test
    public fun uosOsRelease() {
        val root = "src/linux/tests/Uos"
        val info = retrieve(DISTRIBUTIONS, root)!!
        check(info.osType() == Type.Uos)
        check(info.version == Version.Semantic(20, 0, 0))
        check(info.edition == null)
        check(info.codename == null)
    }

    @kotlin.test.Test
    public fun noneInvalidOsRelease() {
        val root = "src/linux/tests/none_invalid_os_release"
        val info = retrieve(DISTRIBUTIONS, root)
        check(info == null)
    }

    @kotlin.test.Test
    public fun noneNoRelease() {
        val root = "src/linux/tests/none_no_release"
        val info = retrieve(DISTRIBUTIONS, root)
        check(info == null)
    }

    @kotlin.test.Test
    public fun noneNoPath() {
        val root = "src/linux/tests/none_no_path"
        val info = retrieve(DISTRIBUTIONS, root)
        check(info == null)
    }

    @kotlin.test.Test
    public fun opencloudosOsRelease() {
        val root = "src/linux/tests/OpenCloudOS"
        val info = retrieve(DISTRIBUTIONS, root)!!
        check(info.osType() == Type.OpenCloudOS)
        check(info.version == Version.Semantic(8, 6, 0))
        check(info.edition == null)
        check(info.codename == null)
    }

    @kotlin.test.Test
    public fun openeulerOsRelease() {
        val root = "src/linux/tests/openEuler"
        val info = retrieve(DISTRIBUTIONS, root)!!
        check(info.osType() == Type.OpenEuler)
        check(info.version == Version.Semantic(22, 3, 0))
        check(info.edition == null)
        check(info.codename == null)
    }

    @kotlin.test.Test
    public fun opensuseTumbleweedOsRelease() {
        val root = "src/linux/tests/openSUSE_Tumbleweed"
        val info = retrieve(DISTRIBUTIONS, root)!!
        check(info.osType() == Type.OpenSuse)
        check(info.version == Version.Semantic(20230816, 0, 0))
        check(info.edition == null)
        check(info.codename == null)
    }

    @kotlin.test.Test
    public fun oracleLinuxOsRelease() {
        val root = "src/linux/tests/OracleLinux"
        val info = retrieve(DISTRIBUTIONS, root)!!
        check(info.osType() == Type.OracleLinux)
        check(info.version == Version.Semantic(8, 1, 0))
        check(info.edition == null)
        check(info.codename == null)
    }

    @kotlin.test.Test
    public fun rhel8OsRelease() {
        val root = "src/linux/tests/RedHatEnterprise_8"
        val info = retrieve(DISTRIBUTIONS, root)!!
        check(info.osType() == Type.RedHatEnterprise)
        check(info.version == Version.Semantic(8, 2, 0))
        check(info.edition == null)
        check(info.codename == null)
    }

    @kotlin.test.Test
    public fun rhel7OsRelease() {
        val root = "src/linux/tests/RedHatEnterprise_7"
        val info = retrieve(DISTRIBUTIONS, root)!!
        check(info.osType() == Type.RedHatEnterprise)
        check(info.version == Version.Semantic(7, 9, 0))
        check(info.edition == null)
        check(info.codename == null)
    }

    @kotlin.test.Test
    public fun redhatRelease() {
        val root = "src/linux/tests/RedHatEnterprise"
        val info = retrieve(DISTRIBUTIONS, root)!!
        check(info.osType() == Type.RedHatEnterprise)
        check(info.version == Version.Custom("XX".toOwned()))
        check(info.edition == null)
        check(info.codename == null)
    }

    @kotlin.test.Test
    public fun redhatReleaseUnknown() {
        val root = "src/linux/tests/RedHatEnterprise_Unknown"
        val info = retrieve(DISTRIBUTIONS, root)!!
        check(info.osType() == Type.RedHatEnterprise)
        check(info.version == Version.Unknown)
        check(info.edition == null)
        check(info.codename == null)
    }

    @kotlin.test.Test
    public fun rocky92Release() {
        val root = "src/linux/tests/RockyLinux-9.2"
        val info = retrieve(DISTRIBUTIONS, root)!!
        check(info.osType() == Type.RockyLinux)
        check(info.version == Version.Semantic(9, 2, 0))
        check(info.edition == null)
        check(info.codename == null)
    }

    @kotlin.test.Test
    public fun suse12OsRelease() {
        val root = "src/linux/tests/SUSE_12"
        val info = retrieve(DISTRIBUTIONS, root)!!
        check(info.osType() == Type.Suse)
        check(info.version == Version.Semantic(12, 5, 0))
        check(info.edition == null)
        check(info.codename == null)
    }

    @kotlin.test.Test
    public fun suse15OsRelease() {
        val root = "src/linux/tests/SUSE_15"
        val info = retrieve(DISTRIBUTIONS, root)!!
        check(info.osType() == Type.Suse)
        check(info.version == Version.Semantic(15, 2, 0))
        check(info.edition == null)
        check(info.codename == null)
    }

    @kotlin.test.Test
    public fun ubuntuOsRelease() {
        val root = "src/linux/tests/Ubuntu"
        val info = retrieve(DISTRIBUTIONS, root)!!
        check(info.osType() == Type.Ubuntu)
        check(info.version == Version.Semantic(18, 10, 0))
        check(info.edition == null)
        check(info.codename == null)
    }

    @kotlin.test.Test
    public fun ultramarineOsRelease() {
        val root = "src/linux/tests/Ultramarine"
        val info = retrieve(DISTRIBUTIONS, root)!!
        check(info.osType() == Type.Ultramarine)
        check(info.version == Version.Semantic(39, 0, 0))
        check(info.edition == null)
        check(info.codename == null)
    }

    @kotlin.test.Test
    public fun voidOsRelease() {
        val root = "src/linux/tests/Void"
        val info = retrieve(DISTRIBUTIONS, root)!!
        check(info.osType() == Type.Void)
        check(info.version == Version.Unknown)
        check(info.edition == null)
        check(info.codename == null)
    }

    @kotlin.test.Test
    public fun cachyOsRelease() {
        val root = "src/linux/tests/CachyOS"
        val info = retrieve(DISTRIBUTIONS, root)!!
        check(info.osType() == Type.CachyOS)
        check(info.version == Version.Unknown)
        check(info.edition == null)
        check(info.codename == null)
    }

    @kotlin.test.Test
    public fun pikaOsRelease() {
        val root = "src/linux/tests/PikaOS"
        val info = retrieve(DISTRIBUTIONS, root)!!
        check(info.osType() == Type.PikaOS)
        check(info.version == Version.Semantic(4, 0, 0))
        check(info.edition == null)
        check(info.codename == null)
    }

    @kotlin.test.Test
    public fun releaseInfoDebug() {
        dbg("{:?}", DISTRIBUTIONS[0])
    }
}
