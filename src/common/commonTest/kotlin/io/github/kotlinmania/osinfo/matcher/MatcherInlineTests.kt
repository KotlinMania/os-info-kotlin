// port-lint: tests matcher.rs
package io.github.kotlinmania.osinfo.matcher

public class MatcherInlineTests {
    @kotlin.test.Test
    public fun trimmed() {
        val data = listOf(Pair("", ""), Pair("test", "test"), Pair(" \t\t test", "test"), Pair("test  \t   ", "test"), Pair("  test \t", "test"))
        val matcher = Matcher.AllTrimmed
        for ((input, expected) in data) {
            val result = matcher.indexOf(input).takeIf { it >= 0 }
            check(result.asDeref() == expected)
        }
    }

    @kotlin.test.Test
    public fun prefixedWord() {
        val data = listOf(Pair("", null), Pair("test", ""), Pair("test1", "1"), Pair("test 1", "1"), Pair(" test 1", "1"), Pair("test 1.2.3", "1.2.3"), Pair(" \t\ttest 1.2.3", "1.2.3"))
        val matcher = Matcher.PrefixedWord(prefix = "test")
        for ((input, expected) in data) {
            val result = matcher.indexOf(input).takeIf { it >= 0 }
            check(result.asDeref() == expected)
        }
    }

    @kotlin.test.Test
    public fun prefixedVersion() {
        val data = listOf(Pair("", null), Pair("test", ""), Pair("test 1", "1"), Pair("test .1", null), Pair("test 1.", null), Pair("test .1.", null), Pair(" test 1", "1"), Pair("test 1.2.3", "1.2.3"), Pair(" \t\ttest 1.2.3", "1.2.3"))
        val matcher = Matcher.PrefixedVersion(prefix = "test")
        for ((input, expected) in data) {
            val result = matcher.indexOf(input).takeIf { it >= 0 }
            check(result.asDeref() == expected)
        }
    }

    @kotlin.test.Test
    public fun keyValue() {
        val data = listOf(Pair("", null), Pair("key", null), Pair("key=value", "value"), Pair("key=1", "1"), Pair("key=\"1\"", "1"), Pair("key=\"CentOS Linux\"", "CentOS Linux"))
        val matcher = Matcher.KeyValue(key = "key")
        for ((input, expected) in data) {
            val result = matcher.indexOf(input).takeIf { it >= 0 }
            check(result.asDeref() == expected)
        }
    }
}
