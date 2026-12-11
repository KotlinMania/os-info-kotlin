// port-lint: source matcher.rs
package io.github.kotlinmania.osinfo.matcher

import io.github.kotlinmania.rustlang.core.slice.len
import io.github.kotlinmania.rustlang.core.str.len

/**
 * An implementation to match on simple strings.
 */
public sealed class Matcher {
    /**
     * Considers the entire string (trimmed) to be the match.
     */
    public data object AllTrimmed : Matcher()
    /**
     * After finding the `prefix` followed by one or more spaces, returns the following word.
     */
    public data class PrefixedWord(public var prefix: String) : Matcher()
    /**
     * Similar to `PrefixedWord`, but only if the word is a valid version.
     */
    public data class PrefixedVersion(public var prefix: String) : Matcher()
    /**
     * Takes a set of lines (separated by `\n`) and searches for the value in a key/value pair
     * separated by the `=` character. For example `VERSION_ID = "8.1"`.
     */
    public data class KeyValue(public var key: String) : Matcher()

    /**
     * Find the match on the input `string`.
     */
    public open fun find(string: String): String? =
        when (this) {
            Matcher.AllTrimmed -> string.trim().toString()
            is PrefixedWord -> {
                val prefix = (this as PrefixedWord).prefix
                findPrefixedWord(string, prefix).map({ it.toOwned() })
            }
            is PrefixedVersion -> {
                val prefix1 = (this as PrefixedVersion).prefix
                findPrefixedWord(string, prefix1).filter({ v -> isValidVersion(v) }).map({ it.toOwned() })
            }
            is KeyValue -> {
                val key = (this as KeyValue).key
                findByKey(string, key).map({ it.toOwned() })
            }
        }
}

public fun findByKey(string: String, key: String): String? {
    val key1 = listOf(key, "=").concat()
    for (line in string.lines()) {
        if (line.startsWith(key1)) {
            return line[key1.len() until line.size].trimMatches({ c: Char -> c == '"' || c.isWhitespace() })
        }
    }
    return null
}

public fun findPrefixedWord(string: String, prefix: String): String? =
    when (val matchVal = string.indexOf(prefix).takeIf { it >= 0 }) {
        null -> {
            null
        }
        else -> {
            val prefixStart = matchVal
            // Ignore prefix and leading whitespace
            val string1 = string.substring(prefixStart + prefix.length).trimStart()
            // Find where the word boundary ends
            val wordEnd = run { val optRecv0 = string1.indexOf({ c: Char -> c.isWhitespace() }).takeIf { it >= 0 }; val optDefault0 = string1.len(); optRecv0 ?: optDefault0 }
            val string2 = string1[0 until wordEnd]
            string2
        }
    }

public fun isValidVersion(word: String): Boolean = !word.startsWith('.') && !word.endsWith('.')
