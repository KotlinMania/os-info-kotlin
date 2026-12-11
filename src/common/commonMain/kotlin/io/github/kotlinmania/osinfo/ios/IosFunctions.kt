package io.github.kotlinmania.osinfo.ios

import io.github.kotlinmania.osinfo.bitness.Bitness
import io.github.kotlinmania.osinfo.info.Info
import io.github.kotlinmania.osinfo.ostype.Type
import io.github.kotlinmania.osinfo.version.Version

public fun currentPlatform(): Info {
    trace("ios::current_platform is called")
    val bitness =
        when (ARCH) {
            "x86", "arm" -> Bitness.X32
            "x86_64", "aarch64" -> Bitness.X64
            else -> Bitness.Unknown
        }
    val info = Info.default().copy(osType = Type.Ios, version = version(), bitness = bitness)
    trace("Returning {:?}", info)
    return info
}

public fun version(): Version =
    when (val matchVal = systemVersion()?.let({ ns -> ns.toString() })) {
        null -> Version.Unknown
        else -> {
            val v = matchVal
            Version.fromString(v)
        }
    }

public fun systemVersion(): Retained<NSString>? {
    val device: Retained<UIDevice> = msgSend(UIDevice.cls(), currentDevice)
    val ver: Retained<NSString> = msgSend(device, systemVersion)
    return ver
}
