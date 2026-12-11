// port-lint: tests uname.rs
package io.github.kotlinmania.osinfo.uname

public class UnameInlineTests {
    @kotlin.test.Test
    public fun unameNonempty() {
        val value = (uname(UnameField.Sysname) ?: error("uname failed"))
        check(!value.isEmpty())
    }
}
