// port-lint: source version.rs
package io.github.kotlinmania.osinfo.version

import io.github.kotlinmania.rustlang.core.result.Result

/**
 * Operating system version.
 */
public sealed class Version {
    /**
     * Unknown version.
     */
    public data object Unknown : Version()
    /**
     * Semantic version (major.minor.patch).
     */
    public data class Semantic(public var field0: ULong, public var field1: ULong, public var field2: ULong) : Version()
    /**
     * Rolling version. Optionally contains the release date in the string format.
     */
    public data class Rolling(public var value: String?) : Version()
    /**
     * Custom version format.
     */
    public data class Custom(public var value: String) : Version()

    public fun rustEquals(other: Version): Boolean = this == other

    public open fun fmt(f: Formatter) {
        when (this) {
            Version.Unknown -> f.append("Unknown")
            is Semantic -> {
                val (major, minor, patch) = this as Semantic
                f.append("$major.$minor.$patch")
            }
            is Rolling -> {
                val (date) = this as Rolling
                val date2 =
                    when (date) {
                        null -> "".toOwned()
                        else -> {
                            val date1 = date
                            " ($date)"
                        }
                    }
                f.append("Rolling Release$date")
            }
            is Custom -> {
                val (version) = this as Custom
                f.append("$version")
            }
        }
    }

    public companion object {
        /**
         * Constructs `VersionType` from the given string.
         *
         * Returns `VersionType.Unknown` if the string is empty. If it can be parsed as a semantic
         * version, then `VersionType.Semantic`, otherwise `VersionType.Custom`.
         *
         * # Examples
         *
         * ```kotlin
         * import osinfo.Version
         *
         * val v = Version.fromString("custom")
         * check(Version.Custom("custom".toOwned()) == v)
         * val v1 = Version.fromString("1.2.3")
         * check(Version.Semantic(1, 2, 3) == v1)
         * ```
         */
        public fun <S : AsRef<String>> fromString(s: S): Version =
            if (s.asRef().isEmpty()) {
                Version.Unknown
            } else when (val matchVal = parseVersion(s.asRef())) {
                null -> {
                    Version.Custom(s.into())
                }
                else -> {
                    val major = matchVal.first
                    val minor = matchVal.second
                    val patch = matchVal.third
                    Version.Semantic(major, minor, patch)
                }
            }

        public fun default(): Version = Version.Unknown
    }
}

public fun parseVersion(s: String): Triple<ULong, ULong, ULong>? {
    val iter = s.trim().splitTerminator('.').fuse()
    val major = (iter.next()?.let({ s1 -> s1.parse().ok() }) ?: return null)
    val minor = ((iter.next() ?: "0").parse().ok() ?: return null)
    val patch = ((iter.next() ?: "0").parse().ok() ?: return null)
    if (iter.next() != null) {
        return null
    }
    return Triple(major, minor, patch)
}
