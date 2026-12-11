// port-lint: tests version.rs
package io.github.kotlinmania.osinfo.version

public class VersionInlineTests {
    @kotlin.test.Test
    public fun parseSemanticVersion() {
        val data = listOf(Pair("", null), Pair("version", null), Pair("1", Triple(1, 0, 0)), Pair("1.", Triple(1, 0, 0)), Pair("1.2", Triple(1, 2, 0)), Pair("1.2.", Triple(1, 2, 0)), Pair("1.2.3", Triple(1, 2, 3)), Pair("1.2.3.", Triple(1, 2, 3)), Pair("1.2.3.  ", Triple(1, 2, 3)), Pair("   1.2.3.", Triple(1, 2, 3)), Pair("   1.2.3.  ", Triple(1, 2, 3)), Pair("1.2.3.4", null), Pair("1.2.3.4.5.6.7.8.9", null))
        for ((s, expected) in data) {
            val result = parseVersion(s)
            check(expected == result)
        }
    }

    @kotlin.test.Test
    public fun fromString() {
        val customVersion = "some version"
        val data = listOf(Pair("", Version.Unknown), Pair("1.2.3", Version.Semantic(1, 2, 3)), Pair(customVersion, Version.Custom(customVersion.toOwned())))
        for ((s, expected) in data) {
            val version = Version.fromString(s)
            check(expected == version)
        }
    }

    @kotlin.test.Test
    public fun default() {
        check(Version.Unknown == Version.default())
    }

    @kotlin.test.Test
    public fun display() {
        val data = listOf(Pair(Version.Unknown, "Unknown"), Pair(Version.Semantic(1, 5, 0), "1.5.0"), Pair(Version.Rolling(null), "Rolling Release"), Pair(Version.Rolling("date".toOwned()), "Rolling Release (date)"))
        for ((version, expected) in data) {
            check(expected == version.toString())
        }
    }
}
