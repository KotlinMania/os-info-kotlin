// port-lint: tests architecture.rs
package io.github.kotlinmania.osinfo.architecture

public class ArchitectureInlineTests {
    @kotlin.test.Test
    public fun unameNonempty() {
        val value = (get() ?: error("architecture::get() failed"))
        check(!value.isEmpty())
    }
}
