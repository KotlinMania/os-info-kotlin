package io.github.kotlinmania.osinfo.macos

import io.github.kotlinmania.osinfo.ostype.Type
import io.github.kotlinmania.osinfo.version.Version

public fun swVersOutput(): String = "ProductName:\tMac OS X\nProductVersion:\t10.10.5\nBuildVersion:\t14F27"

public fun swVersOutputBeta(): String = "ProductName:\tMac OS X\nProductVersion:\t10.15\nBuildVersion:\t19A546d"

public fun swVersOutputDoubleDigitPatchVersion(): String = "ProductName:\tMac OS X\nProductVersion:\t10.15.21\nBuildVersion:\tABCD123"

public class MacosInlineTests {
    @kotlin.test.Test
    public fun osType() {
        val version = currentPlatform()
        check(Type.Macos == version.osType())
    }

    @kotlin.test.Test
    public fun osVersion() {
        val version = version()
        check(Version.Unknown != version)
    }

    @kotlin.test.Test
    public fun stringProductVersion() {
        val version = productVersion()
        check(version != null)
    }

    @kotlin.test.Test
    public fun parseVersion() {
        val parseOutput = parse(swVersOutput())
        check(parseOutput == "10.10.5".toString())
    }

    @kotlin.test.Test
    public fun parseBetaVersion() {
        val parseOutput = parse(swVersOutputBeta())
        check(parseOutput == "10.15".toString())
    }

    @kotlin.test.Test
    public fun parseDoubleDigitPatchVersion() {
        val parseOutput = parse(swVersOutputDoubleDigitPatchVersion())
        check(parseOutput == "10.15.21".toString())
    }
}
