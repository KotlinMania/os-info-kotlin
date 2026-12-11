package io.github.kotlinmania.osinfo.linux

import io.github.kotlinmania.osinfo.info.Info
import io.github.kotlinmania.osinfo.linux.lsbrelease.get
import io.github.kotlinmania.osinfo.ostype.Type

public fun currentPlatform(): Info {
    trace("linux::current_platform is called")
    val info = get().orElse(io.github.kotlinmania.osinfo.linux.filerelease.get).unwrapOrElse({ Info.withType(Type.Linux) })
    info.bitness = io.github.kotlinmania.osinfo.bitness.get()
    info.architecture = io.github.kotlinmania.osinfo.architecture.get()
    trace("Returning {:?}", info)
    return info
}
