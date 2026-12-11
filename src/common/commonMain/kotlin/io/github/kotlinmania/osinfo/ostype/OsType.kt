// port-lint: source os_type.rs
package io.github.kotlinmania.osinfo.ostype

/**
 * A list of supported operating system types.
 */
public sealed class Type {
    /**
     * IBM AIX (<https://en.wikipedia.org/wiki/IBM_AIX>).
     */
    public data object Aix : Type()
    /**
     * AlmaLinux (<https://en.wikipedia.org/wiki/AlmaLinux>).
     */
    public data object AlmaLinux : Type()
    /**
     * Alpaquita Linux (<https://bell-sw.com/alpaquita-linux/>).
     */
    public data object Alpaquita : Type()
    /**
     * Alpine Linux (<https://en.wikipedia.org/wiki/AlpineLinux>).
     */
    public data object Alpine : Type()
    /**
     * ALT Linux (https://en.wikipedia.org/wiki/AltLinux).
     */
    public data object ALTLinux : Type()
    /**
     * Amazon Linux AMI (<https://en.wikipedia.org/wiki/AmazonMachineImage#AmazonLinuxAmi>).
     */
    public data object Amazon : Type()
    /**
     * Android (<https://en.wikipedia.org/wiki/Android_(operatingSystem)>).
     */
    public data object Android : Type()
    /**
     * AOSC OS (<https://aosc.io/aosc-os/>).
     */
    public data object Aosc : Type()
    /**
     * Arch Linux (<https://en.wikipedia.org/wiki/ArchLinux>).
     */
    public data object Arch : Type()
    /**
     * Artix Linux (<https://en.wikipedia.org/wiki/ArtixLinux>).
     */
    public data object Artix : Type()
    /**
     * Bluefin (<https://projectbluefin.io>).
     */
    public data object Bluefin : Type()
    /**
     * CachyOS (<https://en.wikipedia.org/wiki/ArchLinux#Derivatives>).
     */
    public data object CachyOS : Type()
    /**
     * CentOS (<https://en.wikipedia.org/wiki/CentOS>).
     */
    public data object CentOS : Type()
    /**
     * Cygwin (<https://en.wikipedia.org/wiki/Cygwin>).
     */
    public data object Cygwin : Type()
    /**
     * Debian (<https://en.wikipedia.org/wiki/Debian>).
     */
    public data object Debian : Type()
    /**
     * DragonFly BSD (<https://en.wikipedia.org/wiki/DragonFlyBsd>).
     */
    public data object DragonFly : Type()
    /**
     * Elementary OS (<https://en.wikipedia.org/wiki/ElementaryOs>).
     */
    public data object Elementary : Type()
    /**
     * Emscripten (<https://en.wikipedia.org/wiki/Emscripten>).
     */
    public data object Emscripten : Type()
    /**
     * EndeavourOS (<https://en.wikipedia.org/wiki/EndeavourOS>).
     */
    public data object EndeavourOS : Type()
    /**
     * Fedora (<https://en.wikipedia.org/wiki/Fedora_(operatingSystem)>).
     */
    public data object Fedora : Type()
    /**
     * FreeBSD (<https://en.wikipedia.org/wiki/FreeBSD>).
     */
    public data object FreeBSD : Type()
    /**
     * Garuda Linux (<https://en.wikipedia.org/wiki/GarudaLinux>)
     */
    public data object Garuda : Type()
    /**
     * Gentoo Linux (<https://en.wikipedia.org/wiki/GentooLinux>).
     */
    public data object Gentoo : Type()
    /**
     * HardenedBSD (https://hardenedbsd.org/).
     */
    public data object HardenedBSD : Type()
    /**
     * Illumos (https://en.wikipedia.org/wiki/Illumos).
     */
    public data object Illumos : Type()
    /**
     * instantOS (<https://instantos.io/>).
     */
    public data object InstantOS : Type()
    /**
     * iOS (<https://en.wikipedia.org/wiki/iOS>).
     */
    public data object Ios : Type()
    /**
     * Kali Linux (https://en.wikipedia.org/wiki/KaliLinux).
     */
    public data object Kali : Type()
    /**
     * Linux based operating system (<https://en.wikipedia.org/wiki/Linux>).
     */
    public data object Linux : Type()
    /**
     * Mabox (<https://maboxlinux.org/>).
     */
    public data object Mabox : Type()
    /**
     * Mac OS X/OS X/macOS (<https://en.wikipedia.org/wiki/MacOS>).
     */
    public data object Macos : Type()
    /**
     * Manjaro (<https://en.wikipedia.org/wiki/Manjaro>).
     */
    public data object Manjaro : Type()
    /**
     * Mariner (<https://en.wikipedia.org/wiki/CBL-Mariner>).
     */
    public data object Mariner : Type()
    /**
     * MidnightBSD (<https://en.wikipedia.org/wiki/MidnightBSD>).
     */
    public data object MidnightBSD : Type()
    /**
     * Mint (<https://en.wikipedia.org/wiki/LinuxMint>).
     */
    public data object Mint : Type()
    /**
     * NetBSD (<https://en.wikipedia.org/wiki/NetBSD>).
     */
    public data object NetBSD : Type()
    /**
     * NixOS (<https://en.wikipedia.org/wiki/NixOS>).
     */
    public data object NixOS : Type()
    /**
     * Nobara (<https://nobaraproject.org/>).
     */
    public data object Nobara : Type()
    /**
     * OpenBSD (<https://en.wikipedia.org/wiki/OpenBSD>).
     */
    public data object OpenBSD : Type()
    /**
     * OpenCloudOS (<https://www.opencloudos.org>).
     */
    public data object OpenCloudOS : Type()
    /**
     * openEuler (<https://en.wikipedia.org/wiki/EulerOS>).
     */
    public data object OpenEuler : Type()
    /**
     * openSUSE (<https://en.wikipedia.org/wiki/OpenSUSE>).
     */
    public data object OpenSuse : Type()
    /**
     * Oracle Linux (<https://en.wikipedia.org/wiki/OracleLinux>).
     */
    public data object OracleLinux : Type()
    /**
     * PikaOS (<https://wiki.pika-os.com/en/home>)
     */
    public data object PikaOS : Type()
    /**
     * Pop!_OS (<https://en.wikipedia.org/wiki/Pop!_OS>)
     */
    public data object Pop : Type()
    /**
     * Raspberry Pi OS (<https://en.wikipedia.org/wiki/RaspberryPiOs>).
     */
    public data object Raspbian : Type()
    /**
     * Red Hat Linux (<https://en.wikipedia.org/wiki/RedHatLinux>).
     */
    public data object Redhat : Type()
    /**
     * Red Hat Enterprise Linux (<https://en.wikipedia.org/wiki/RedHatEnterpriseLinux>).
     */
    public data object RedHatEnterprise : Type()
    /**
     * Redox (<https://en.wikipedia.org/wiki/Redox_(operatingSystem)>).
     */
    public data object Redox : Type()
    /**
     * Rocky Linux (<https://en.wikipedia.org/wiki/RockyLinux>).
     */
    public data object RockyLinux : Type()
    /**
     * Solus (<https://en.wikipedia.org/wiki/Solus_(operatingSystem)>).
     */
    public data object Solus : Type()
    /**
     * SUSE Linux Enterprise Server (<https://en.wikipedia.org/wiki/SuseLinuxEnterprise>).
     */
    public data object Suse : Type()
    /**
     * Ubuntu (<https://en.wikipedia.org/wiki/Ubuntu_(operatingSystem)>).
     */
    public data object Ubuntu : Type()
    /**
     * Ultramarine (<https://ultramarine-linux.org/>).
     */
    public data object Ultramarine : Type()
    /**
     * Uos (<https://uos.uniontech.com/>).
     */
    public data object Uos : Type()
    /**
     * Void Linux (<https://en.wikipedia.org/wiki/VoidLinux>).
     */
    public data object Void : Type()
    /**
     * Zorin OS (<https://en.wikipedia.org/wiki/ZorinOs>).
     */
    public data object Zorin : Type()
    /**
     * Unknown operating system.
     */
    public data object Unknown : Type()
    /**
     * Windows (<https://en.wikipedia.org/wiki/MicrosoftWindows>).
     */
    public data object Windows : Type()

    public fun rustEquals(other: Type): Boolean = this == other

    private fun kmDiscriminant(): Int =
        when (this) {
        Aix -> 0
        AlmaLinux -> 1
        Alpaquita -> 2
        Alpine -> 3
        ALTLinux -> 4
        Amazon -> 5
        Android -> 6
        Aosc -> 7
        Arch -> 8
        Artix -> 9
        Bluefin -> 10
        CachyOS -> 11
        CentOS -> 12
        Cygwin -> 13
        Debian -> 14
        DragonFly -> 15
        Elementary -> 16
        Emscripten -> 17
        EndeavourOS -> 18
        Fedora -> 19
        FreeBSD -> 20
        Garuda -> 21
        Gentoo -> 22
        HardenedBSD -> 23
        Illumos -> 24
        InstantOS -> 25
        Ios -> 26
        Kali -> 27
        Linux -> 28
        Mabox -> 29
        Macos -> 30
        Manjaro -> 31
        Mariner -> 32
        MidnightBSD -> 33
        Mint -> 34
        NetBSD -> 35
        NixOS -> 36
        Nobara -> 37
        OpenBSD -> 38
        OpenCloudOS -> 39
        OpenEuler -> 40
        OpenSuse -> 41
        OracleLinux -> 42
        PikaOS -> 43
        Pop -> 44
        Raspbian -> 45
        Redhat -> 46
        RedHatEnterprise -> 47
        Redox -> 48
        RockyLinux -> 49
        Solus -> 50
        Suse -> 51
        Ubuntu -> 52
        Ultramarine -> 53
        Uos -> 54
        Void -> 55
        Zorin -> 56
        Unknown -> 57
        Windows -> 58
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
            Type.Alpaquita -> f.append("Alpaquita Linux")
            Type.Alpine -> f.append("Alpine Linux")
            Type.AlmaLinux -> f.append("AlmaLinux")
            Type.ALTLinux -> f.append("ALT Linux")
            Type.Amazon -> f.append("Amazon Linux AMI")
            Type.Aosc -> f.append("AOSC OS")
            Type.Arch -> f.append("Arch Linux")
            Type.Bluefin -> f.append("Bluefin")
            Type.CachyOS -> f.append("CachyOS Linux")
            Type.Artix -> f.append("Artix Linux")
            Type.DragonFly -> f.append("DragonFly BSD")
            Type.Elementary -> f.append("Elementary OS")
            Type.Garuda -> f.append("Garuda Linux")
            Type.Gentoo -> f.append("Gentoo Linux")
            Type.Illumos -> f.append("illumos")
            Type.InstantOS -> f.append("instantOS")
            Type.Ios -> f.append("iOS")
            Type.Kali -> f.append("Kali Linux")
            Type.Macos -> f.append("Mac OS")
            Type.MidnightBSD -> f.append("Midnight BSD")
            Type.Mint -> f.append("Linux Mint")
            Type.Nobara -> f.append("Nobara Linux")
            Type.OpenEuler -> f.append("EulerOS")
            Type.OracleLinux -> f.append("Oracle Linux")
            Type.PikaOS -> f.append("PikaOS")
            Type.Pop -> f.append("Pop!_OS")
            Type.Raspbian -> f.append("Raspberry Pi OS")
            Type.Redhat -> f.append("Red Hat Linux")
            Type.RedHatEnterprise -> f.append("Red Hat Enterprise Linux")
            Type.RockyLinux -> f.append("Rocky Linux")
            Type.Suse -> f.append("SUSE Linux Enterprise Server")
            Type.Ultramarine -> f.append("Ultramarine Linux")
            Type.Uos -> f.append("UOS")
            Type.Void -> f.append("Void Linux")
            Type.Zorin -> f.append("Zorin OS")
            else -> f.append("${this}")
        }
    }

    public companion object {
        public fun default(): Type = Type.Unknown
    }
}
