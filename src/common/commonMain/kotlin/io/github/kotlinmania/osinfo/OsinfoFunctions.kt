package io.github.kotlinmania.osinfo

import io.github.kotlinmania.osinfo.imp.currentPlatform
import io.github.kotlinmania.osinfo.info.Info

/**
 * Returns information about the current operating system (type, version, edition, etc.).
 *
 * # Examples
 *
 * ```kotlin
 * val info = osinfo.get()
 * // Print full information:
 * println("OS information: $info")
 * // Print information separately:
 * println("Type: ${info.osType()}")
 * println("Version: ${info.version()}")
 * println("Edition: ${info.edition()}")
 * println("Codename: ${info.codename()}")
 * println("Bitness: ${info.bitness()}")
 * println("Architecture: ${info.architecture()}")
 * ```
 */
public fun get(): Info = currentPlatform()
