// port-lint: source info.rs
package io.github.kotlinmania.osinfo.info

import io.github.kotlinmania.osinfo.bitness.Bitness
import io.github.kotlinmania.osinfo.ostype.Type
import io.github.kotlinmania.osinfo.version.Version

/**
 * Holds information about operating system (type, version, etc.).
 *
 * The best way to get string representation of the operation system information is to use its
 * `Display` implementation.
 *
 * # Examples
 *
 * ```kotlin
 * val info = osinfo.get()
 * println("OS information: $info")
 * ```
 */
public open class Info(
    /**
     * Operating system type. See `Type` for details.
     */
    public var osType: Type,
    /**
     * Operating system version. See `Version` for details.
     */
    public var version: Version,
    /**
     * Operating system edition.
     */
    public var edition: String?,
    /**
     * Operating system codename.
     */
    public var codename: String?,
    /**
     * Operating system architecture in terms of how many bits compose the basic values it can deal
     * with. See `Bitness` for details.
     */
    public var bitness: Bitness,
    /**
     * Processor architecture.
     */
    public var architecture: String?,
) {
    public open fun clone(): Info = Info(osType, version, edition, codename, bitness, architecture)

    /**
     * Returns operating system type. See `Type` for details.
     *
     * # Examples
     *
     * ```kotlin
     * import osinfo.Info
     * import osinfo.Type
     *
     * val info = Info.unknown()
     * check(Type.Unknown == info.osType())
     * ```
     */
    public open fun osType(): Type = this.osType

    /**
     * Returns operating system version. See `Version` for details.
     *
     * # Examples
     *
     * ```kotlin
     * import osinfo.Info
     * import osinfo.Version
     *
     * val info = Info.unknown()
     * check(Version.Unknown == info.version())
     * ```
     */
    public open fun version(): Version = this.version

    /**
     * Returns optional operation system edition.
     *
     * # Examples
     *
     * ```kotlin
     * import osinfo.Info
     *
     * val info = Info.unknown()
     * check(null == info.edition())
     * ```
     */
    public open fun edition(): String? = this.edition?.let({ it.asRef() })

    /**
     * Returns optional operation system `codename`.
     *
     * # Examples
     *
     * ```kotlin
     * import osinfo.Info
     *
     * val info = Info.unknown()
     * check(null == info.codename())
     * ```
     */
    public open fun codename(): String? = this.codename?.let({ it.asRef() })

    /**
     * Returns operating system bitness. See `Bitness` for details.
     *
     * # Examples
     *
     * ```kotlin
     * import osinfo.Bitness
     * import osinfo.Info
     *
     * val info = Info.unknown()
     * check(Bitness.Unknown == info.bitness())
     * ```
     */
    public open fun bitness(): Bitness = this.bitness

    /**
     * Returns operating system architecture.
     *
     * # Examples
     *
     * ```kotlin
     * import osinfo.Info
     *
     * val info = Info.unknown()
     * check(null == info.architecture())
     * ```
     */
    public open fun architecture(): String? = this.architecture?.let({ it.asRef() })

    public open fun fmt(f: Formatter) {
        f.append("${this.osType}")
        if (this.version != Version.Unknown) {
            f.append(" ${this.version}")
        }
        when (val matchVal = this.edition) {
            null -> {}
            else -> {
                val edition = matchVal
                f.append(" ($edition)")
            }
        }
        when (val matchVal1 = this.codename) {
            null -> {}
            else -> {
                val codename = matchVal1
                f.append(" ($codename)")
            }
        }
        f.append(" [${this.bitness}]")
    }

    public companion object {
        /**
         * Constructs a new `Info` instance with unknown type, version and bitness.
         *
         * # Examples
         *
         * ```kotlin
         * import osinfo.Bitness
         * import osinfo.Info
         * import osinfo.Type
         * import osinfo.Version
         *
         * val info = Info.unknown()
         * check(Type.Unknown == info.osType())
         * check(Version.Unknown == info.version())
         * check(null == info.edition())
         * check(null == info.codename())
         * check(Bitness.Unknown == info.bitness())
         * check(null == info.architecture())
         * ```
         */
        public fun unknown(): Info = Info(osType = Type.Unknown, version = Version.Unknown, edition = null, codename = null, bitness = Bitness.Unknown, architecture = null)

        /**
         * Constructs a new `Info` instance with the specified operating system type.
         *
         * # Examples
         *
         * ```kotlin
         * import osinfo.Bitness
         * import osinfo.Info
         * import osinfo.Type
         * import osinfo.Version
         *
         * val osType = Type.Linux
         * val info = Info.withType(osType)
         * check(osType == info.osType())
         * check(Version.Unknown == info.version())
         * check(null == info.edition())
         * check(null == info.codename())
         * check(Bitness.Unknown == info.bitness())
         * check(null == info.architecture())
         * ```
         */
        public fun withType(osType: Type): Info = Info.default().copy(osType = osType)

        public fun default(): Info = Info.unknown()
    }
}
