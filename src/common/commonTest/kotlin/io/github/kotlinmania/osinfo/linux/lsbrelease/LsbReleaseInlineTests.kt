// port-lint: tests linux/lsb_release.rs
package io.github.kotlinmania.osinfo.linux.lsbrelease

public fun file(): String = "\nDistributor ID:\tDebian\nDescription:\tDebian GNU/Linux 7.8 (wheezy)\nRelease:\t7.8\nCodename:\twheezy\n"

public fun alpaquitaFile(): String = "\nDistributor ID: Alpaquita\nDescription:    BellSoft Alpaquita Linux Stream 23 (musl)\nRelease:        23\nCodename:       n/a"

public fun altFile(): String = "\nDistributor ID: ALT\nDescription:    ALT p11 Starterkit (Salvia)\nRelease:        n/a\nCodename:       Salvia"

public fun aoscFile(): String = "\nDistributor ID: AOSC OS\nDescription:    AOSC OS\nRelease:        12.3.1\nCodename:       localhost"

public fun archFile(): String = "\nLSB Version:\t1.4\nDistributor ID:\tArch\nDescription:\tArch Linux\nRelease:\trolling\nCodename:\tn/a"

public fun artixFile(): String = "\nLSB Version:\tn/a\nDistributor ID:\tArtix\nDescription:\tArtix Linux\nRelease:\trolling\nCodename:\tn/a"

public fun fedoraFile(): String = "\nLSB Version:    :core-4.1-amd64:core-4.1-noarch:cxx-4.1-amd64:cxx-4.1-noarch\nDistributor ID: Fedora\nDescription:    Fedora release 26 (Twenty Six)\nRelease:    26\nCodename:   TwentySix\n"

public fun kali20232File(): String = "\nDistributor ID: Kali\nDescription:    Kali GNU/Linux Rolling\nRelease:        2023.2\nCodename:       kali-rolling\n"

public fun ubuntuFile(): String = "Distributor ID: Ubuntu\nDescription:    Ubuntu 16.04.5 LTS\nRelease:        16.04\nCodename:       xenial"

public fun mintFile(): String = "Distributor ID:\tLinuxmint\nDescription:\t    Linux Mint 20\nRelease:\t        20\nCodename:\t        ulyana"

public fun nixosFile(): String = "Distributor ID: NixOS\nDescription:    NixOS 21.05 (Okapi)\nRelease:        21.05pre275822.916ee862e87\nCodename:       okapi"

public fun nobaraFile(): String = "LSB Version:\tn/a\nDistributor ID:\tNobaraLinux\nDescription:\tNobara Linux 39 (KDE Plasma)\nRelease:\t39\nCodename:\tn/a\n"

public fun uosFile(): String = "Distributor ID: uos\nDescription:\t UnionTech OS 20\nRelease:\t     20\nCodename:\t     eagle\n"

// Amazon Linux 1 uses a separate Distributor ID and Release format from Amazon Linux 2
public fun amazon1File(): String = "LSB Version:\t:base-4.0-amd64:base-4.0-noarch:core-4.0-amd64:core-4.0-noarch\nDistributor ID:\tAmazonAMI\nDescription:\tAmazon Linux AMI release 2018.03\nRelease:\t2018.03\nCodename:\tn/a\n"

// Amazon Linux 2 uses a separate Distributor ID and Release format from Amazon Linux 1
public fun amazon2File(): String = "LSB Version:\t:core-4.1-amd64:core-4.1-noarch\nDistributor ID:\tAmazon\nDescription:\tAmazon Linux release 2 (Karoo)\nRelease:\t2\nCodename:\tKaroo\n"

public fun rhel8File(): String = "LSB Version:\t:core-4.1-amd64:core-4.1-noarch\nDistributor ID:\tRedHatEnterprise\nDescription:\tRed Hat Enterprise Linux release 8.1 (Ootpa)\nRelease:\t8.1\nCodename:\tOotpa\n"

public fun rhel7File(): String = "LSB Version:\t:core-4.1-amd64:core-4.1-noarch\nDistributor ID:\tRedHatEnterpriseServer\nDescription:\tRed Hat Enterprise Linux Server release 7.7 (Maipo)\nRelease:\t7.7\nCodename:\tMaipo\n"

public fun rhel6File(): String = "LSB Version:\t:base-4.0-amd64:base-4.0-noarch:core-4.0-amd64:core-4.0-noarch:graphics-4.0-amd64:graphics-4.0-noarch:printing-4.0-amd64:printing-4.0-noarch\nDistributor ID:\tRedHatEnterpriseServer\nDescription:\tRed Hat Enterprise Linux Server release 6.10 (Santiago)\nRelease:\t6.10\nCodename:\tSantiago\n"

public fun suseEnterprise151File(): String = "LSB Version:\tn/a\nDistributor ID:\tSUSE\nDescription:\tSUSE Linux Enterprise Server 15 SP1\nRelease:\t15.1\nCodename:\tn/a\n"

public fun suseEnterprise125File(): String = "LSB Version:\tn/a\nDistributor ID:\tSUSE\nDescription:\tSUSE Linux Enterprise Server 12 SP5\nRelease:\t12.5\nCodename:\tn/a\n"

public fun raspberryOsFile(): String = "LSB Version:   n/a\nDistributor ID: Raspbian\nDescription:    Raspbian GNU/Linux 10 (buster)\nRelease:        10\nCodename:       n/a\n"

public fun openSuse151File(): String = "LSB Version:\tn/a\nDistributor ID:\topenSUSE\nDescription:\topenSUSE Leap 15.1\nRelease:\t15.1\nCodename:\tn/a\n"

public fun oracleServerLinux75File(): String = "LSB Version:\t:core-4.1-amd64:core-4.1-noarch\nDistributor ID:\tOracleServer\nDescription:\tOracle Linux Server release 7.5\nRelease:\t7.5\nCodename:\tn/a\n"

public fun oracleServerLinux81File(): String = "LSB Version:\t:core-4.1-amd64:core-4.1-noarch\nDistributor ID:\tOracleServer\nDescription:\tOracle Linux Server release 8.1\nRelease:\t8.1\nCodename:\tn/a\n"

public fun popOs2004LtsFile(): String = "No LSB modules are available.\nDistributor ID: Pop\nDescription: Pop!_OS 20.04 LTS\nRelease: 20.04\nCodename: focal\n"

public fun solus41File(): String = "LSB Version:\t1.4\nDistributor ID:\tSolus\nDescription:\tSolus\nRelease:\t4.1\nCodename:\tfortitude\n"

public fun manjaro1902File(): String = "LSB Version:    n/a\nDistributor ID: ManjaroLinux\nDescription:    Manjaro Linux\nRelease:        19.0.2\nCodename:       n/a\n"

public fun manjaroArm2404(): String = "LSB Version:    n/a\nDistributor ID: Manjaro-ARM\nDescription:    Manjaro ARM Linux\nRelease:        24.04\nCodename:       n/a\n"

public fun marinerFile(): String = "LSB Version:    n/a\nDistributor ID: Mariner\nDescription:    CBL-Mariner 2.0.20220210\nRelease:        2.0.20220210\nCodename:       Mariner\n"

public fun endeavourosFile(): String = "LSB Version:\t1.4\nDistributor ID:\tEndeavourOS\nDescription:\tEndeavourOS Linux\nRelease:\trolling\nCodename:\tn/a\n"

public fun ultramarineFile(): String = "LSB Version:    n/a\nDistributor ID: UltramarineLinux\nDescription:    Ultramarine Linux 39 (Kuma)\nRelease:        39\nCodename:       kuma\n"

public fun voidFile(): String = "LSB Version:        n/a\nDistributor ID:        Void\nDescription:        Void Linux\nRelease:        rolling\nCodename:        n/a\n"

public fun cachyosFile(): String = "Distributor ID: cachyos\nDescription:\t CachyOS\nRelease:\t     rolling\nCodename:\t     n/a\n"

public fun pikaosFile(): String = "Distributor ID: Pika\n         Description:    PikaOS 4\n         Release:        4\n         Codename:       nest\n         "

public class LsbReleaseInlineTests {
    @kotlin.test.Test
    public fun debian() {
        val parseResults = parse(file())
        check(parseResults.distribution == "Debian".toString())
        check(parseResults.version == "7.8".toString())
        check(parseResults.codename == "wheezy".toString())
    }

    @kotlin.test.Test
    public fun alpaquita() {
        val parseResults = parse(alpaquitaFile())
        check(parseResults.distribution == "Alpaquita".toString())
        check(parseResults.version == "23".toString())
        check(parseResults.codename == null)
    }

    @kotlin.test.Test
    public fun altlinux() {
        val parseResults = parse(altFile())
        check(parseResults.distribution == "ALT".toString())
        check(parseResults.version == "n/a".toString())
        check(parseResults.codename == "Salvia".toString())
    }

    @kotlin.test.Test
    public fun aosc() {
        val parseResults = parse(aoscFile())
        check(parseResults.distribution == "AOSC".toString())
        check(parseResults.version == "12.3.1".toString())
        check(parseResults.codename == "localhost".toString())
    }

    @kotlin.test.Test
    public fun arch() {
        val parseResults = parse(archFile())
        check(parseResults.distribution == "Arch".toString())
        check(parseResults.version == "rolling".toString())
        check(parseResults.codename == null)
    }

    @kotlin.test.Test
    public fun artix() {
        val parseResults = parse(artixFile())
        check(parseResults.distribution == "Artix".toString())
        check(parseResults.version == "rolling".toString())
        check(parseResults.codename == null)
    }

    @kotlin.test.Test
    public fun fedora() {
        val parseResults = parse(fedoraFile())
        check(parseResults.distribution == "Fedora".toString())
        check(parseResults.version == "26".toString())
        check(parseResults.codename == "TwentySix".toString())
    }

    @kotlin.test.Test
    public fun kali20232() {
        val parseResults = parse(kali20232File())
        check(parseResults.distribution == "Kali".toString())
        check(parseResults.version == "2023.2".toString())
        check(parseResults.codename == "kali-rolling".toString())
    }

    @kotlin.test.Test
    public fun ubuntu() {
        val parseResults = parse(ubuntuFile())
        check(parseResults.distribution == "Ubuntu".toString())
        check(parseResults.version == "16.04".toString())
        check(parseResults.codename == "xenial".toString())
    }

    @kotlin.test.Test
    public fun mint() {
        val parseResults = parse(mintFile())
        check(parseResults.distribution == "Linuxmint".toString())
        check(parseResults.version == "20".toString())
        check(parseResults.codename == "ulyana".toString())
    }

    @kotlin.test.Test
    public fun nixos() {
        val parseResults = parse(nixosFile())
        check(parseResults.distribution == "NixOS".toString())
        check(parseResults.version == "21.05pre275822.916ee862e87".toString())
        check(parseResults.codename == "okapi".toString())
    }

    @kotlin.test.Test
    public fun nobara() {
        val parseResults = parse(nobaraFile())
        check(parseResults.distribution == "NobaraLinux".toString())
        check(parseResults.version == "39".toString())
        check(parseResults.codename == null)
    }

    @kotlin.test.Test
    public fun uos() {
        val parseResults = parse(uosFile())
        check(parseResults.distribution == "uos".toString())
        check(parseResults.version == "20".toString())
        check(parseResults.codename == "eagle".toString())
    }

    @kotlin.test.Test
    public fun amazon1() {
        val parseResults = parse(amazon1File())
        check(parseResults.distribution == "AmazonAMI".toString())
        check(parseResults.version == "2018.03".toString())
        check(parseResults.codename == null)
    }

    @kotlin.test.Test
    public fun amazon2() {
        val parseResults = parse(amazon2File())
        check(parseResults.distribution == "Amazon".toString())
        check(parseResults.version == "2".toString())
        check(parseResults.codename == "Karoo".toString())
    }

    @kotlin.test.Test
    public fun redhatEnterprise8() {
        val parseResults = parse(rhel8File())
        check(parseResults.distribution == "RedHatEnterprise".toString())
        check(parseResults.version == "8.1".toString())
        check(parseResults.codename == "Ootpa".toString())
    }

    @kotlin.test.Test
    public fun redhatEnterprise7() {
        val parseResults = parse(rhel7File())
        check(parseResults.distribution == "RedHatEnterpriseServer".toString())
        check(parseResults.version == "7.7".toString())
        check(parseResults.codename == "Maipo".toString())
    }

    @kotlin.test.Test
    public fun redhatEnterprise6() {
        val parseResults = parse(rhel6File())
        check(parseResults.distribution == "RedHatEnterpriseServer".toString())
        check(parseResults.version == "6.10".toString())
        check(parseResults.codename == "Santiago".toString())
    }

    @kotlin.test.Test
    public fun suseEnterprise151() {
        val parseResults = parse(suseEnterprise151File())
        check(parseResults.distribution == "SUSE".toString())
        check(parseResults.version == "15.1".toString())
        check(parseResults.codename == null)
    }

    @kotlin.test.Test
    public fun suseEnterprise125() {
        val parseResults = parse(suseEnterprise125File())
        check(parseResults.distribution == "SUSE".toString())
        check(parseResults.version == "12.5".toString())
        check(parseResults.codename == null)
    }

    @kotlin.test.Test
    public fun openSuse151() {
        val parseResults = parse(openSuse151File())
        check(parseResults.distribution == "openSUSE".toString())
        check(parseResults.version == "15.1".toString())
        check(parseResults.codename == null)
    }

    @kotlin.test.Test
    public fun oracleLinux75() {
        val parseResults = parse(oracleServerLinux75File())
        check(parseResults.distribution == "OracleServer".toString())
        check(parseResults.version == "7.5".toString())
        check(parseResults.codename == null)
    }

    @kotlin.test.Test
    public fun oracleLinux81() {
        val parseResults = parse(oracleServerLinux81File())
        check(parseResults.distribution == "OracleServer".toString())
        check(parseResults.version == "8.1".toString())
        check(parseResults.codename == null)
    }

    @kotlin.test.Test
    public fun popOs2004Lts() {
        val parseResults = parse(popOs2004LtsFile())
        check(parseResults.distribution == "Pop".toString())
        check(parseResults.version == "20.04".toString())
        check(parseResults.codename == "focal".toString())
    }

    @kotlin.test.Test
    public fun solus41() {
        val parseResults = parse(solus41File())
        check(parseResults.distribution == "Solus".toString())
        check(parseResults.version == "4.1".toString())
        check(parseResults.codename == "fortitude".toString())
    }

    @kotlin.test.Test
    public fun manjaro() {
        val parseResults = parse(manjaro1902File())
        check(parseResults.distribution == "ManjaroLinux".toString())
        check(parseResults.version == "19.0.2".toString())
        check(parseResults.codename == null)
    }

    @kotlin.test.Test
    public fun manjaroArm() {
        val parseResults = parse(manjaroArm2404())
        check(parseResults.distribution == "Manjaro-ARM".toString())
        check(parseResults.version == "24.04".toString())
        check(parseResults.codename == null)
    }

    @kotlin.test.Test
    public fun mariner() {
        val parseResults = parse(marinerFile())
        check(parseResults.distribution == "Mariner".toString())
        check(parseResults.version == "2.0.20220210".toString())
        check(parseResults.codename == "Mariner".toString())
    }

    @kotlin.test.Test
    public fun endeavouros() {
        val parseResults = parse(endeavourosFile())
        check(parseResults.distribution == "EndeavourOS".toString())
        check(parseResults.version == "rolling".toString())
        check(parseResults.codename == null)
    }

    @kotlin.test.Test
    public fun ultramarine() {
        val parseResults = parse(ultramarineFile())
        check(parseResults.distribution == "UltramarineLinux".toString())
        check(parseResults.version == "39".toString())
        check(parseResults.codename == "kuma".toString())
    }

    @kotlin.test.Test
    public fun voidLinux() {
        val parseResults = parse(voidFile())
        check(parseResults.distribution == "Void".toString())
        check(parseResults.version == "rolling".toString())
    }

    @kotlin.test.Test
    public fun raspbian() {
        val parseResults = parse(raspberryOsFile())
        check(parseResults.distribution == "Raspbian".toString())
        check(parseResults.version == "10".toString())
        check(parseResults.codename == null)
    }

    @kotlin.test.Test
    public fun cachyos() {
        val parseResults = parse(cachyosFile())
        check(parseResults.distribution == "cachyos".toString())
        check(parseResults.version == "rolling".toString())
    }

    @kotlin.test.Test
    public fun pikaos() {
        val parseResults = parse(pikaosFile())
        check(parseResults.distribution == "Pika".toString())
        check(parseResults.version == "4".toString())
    }
}
