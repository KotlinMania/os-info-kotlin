package io.github.kotlinmania.osinfo.unknown

import io.github.kotlinmania.osinfo.ostype.Type

public class UnknownInlineTests {
    @kotlin.test.Test
    public fun osType() {
        val version = currentPlatform()
        check(Type.Unknown == version.osType())
    }
}
