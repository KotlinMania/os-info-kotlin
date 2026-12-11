// port-lint: tests bitness.rs
package io.github.kotlinmania.osinfo.bitness

public class BitnessInlineTests {
    @kotlin.test.Test
    public fun getBitness() {
        val b = get()
        check(b != Bitness.Unknown)
    }

    @kotlin.test.Test
    public fun display() {
        val data = listOf(Pair(Bitness.Unknown, "unknown bitness"), Pair(Bitness.X32, "32-bit"), Pair(Bitness.X64, "64-bit"))
        for ((bitness, expected) in data) {
            check(bitness.toString() == expected)
        }
    }
}
