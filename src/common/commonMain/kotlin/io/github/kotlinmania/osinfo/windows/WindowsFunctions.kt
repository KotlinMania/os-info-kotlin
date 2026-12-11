package io.github.kotlinmania.osinfo.windows

import io.github.kotlinmania.osinfo.info.Info
import io.github.kotlinmania.osinfo.windows.winapi.get

public fun currentPlatform(): Info {
    trace("windows::current_platform is called")
    val info = get()
    trace("Returning {:?}", info)
    return info
}
