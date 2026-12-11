package io.github.kotlinmania.osinfo.ios

import io.github.kotlinmania.osinfo.ostype.Type

public class IosInlineTests {
    @kotlin.test.Test
    public fun osType() {
        val version = currentPlatform()
        check(Type.Ios == version.osType())
    }
}
