package io.github.kotlinmania.osinfo.windows

import io.github.kotlinmania.osinfo.ostype.Type

public class WindowsInlineTests {
    @kotlin.test.Test
    public fun osType() {
        val version = currentPlatform()
        check(Type.Windows == version.osType())
        check(version.edition() != null)
    }
}
