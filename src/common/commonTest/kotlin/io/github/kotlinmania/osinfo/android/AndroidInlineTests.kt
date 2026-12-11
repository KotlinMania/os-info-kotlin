package io.github.kotlinmania.osinfo.android

import io.github.kotlinmania.osinfo.ostype.Type

public class AndroidInlineTests {
    @kotlin.test.Test
    public fun osType() {
        val version = currentPlatform()
        check(Type.Android == version.osType())
    }
}
