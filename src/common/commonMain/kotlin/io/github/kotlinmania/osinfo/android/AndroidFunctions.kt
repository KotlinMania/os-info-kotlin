package io.github.kotlinmania.osinfo.android

import io.github.kotlinmania.osinfo.bitness.Bitness
import io.github.kotlinmania.osinfo.info.Info
import io.github.kotlinmania.osinfo.ostype.Type
import io.github.kotlinmania.osinfo.version.Version

public fun currentPlatform(): Info {
    trace("android::current_platform is called")
    val bitness =
        when (ARCH) {
            "x86", "arm" -> Bitness.X32
            "x86_64", "aarch64" -> Bitness.X64
            else -> Bitness.Unknown
        }
    val info = Info.default().copy(osType = Type.Android, version = version(), bitness = bitness)
    trace("Returning {:?}", info)
    return info
}

public fun version(): Version {
    val androidSystemProperties = AndroidSystemProperties.new()
    return when (val matchVal = androidSystemProperties.get("ro.build.version.release")) {
        null -> Version.Unknown
        else -> {
            val v = matchVal
            Version.fromString(v)
        }
    }
}
