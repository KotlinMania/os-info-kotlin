package io.github.kotlinmania.osinfo.unknown

import io.github.kotlinmania.osinfo.info.Info

public fun currentPlatform(): Info {
    trace("unknown::current_platform is called")
    return Info.unknown()
}
