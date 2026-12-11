// port-lint: source architecture.rs
package io.github.kotlinmania.osinfo.architecture

import io.github.kotlinmania.osinfo.uname.UnameField
import io.github.kotlinmania.osinfo.uname.uname

public fun get(): String? = uname(UnameField.Machine)
