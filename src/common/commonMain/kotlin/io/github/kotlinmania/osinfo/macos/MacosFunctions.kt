package io.github.kotlinmania.osinfo.macos

import io.github.kotlinmania.osinfo.architecture.get
import io.github.kotlinmania.osinfo.bitness.Bitness
import io.github.kotlinmania.osinfo.info.Info
import io.github.kotlinmania.osinfo.matcher.Matcher
import io.github.kotlinmania.osinfo.ostype.Type
import io.github.kotlinmania.osinfo.version.Version
import io.github.kotlinmania.rustlang.core.result.Result

public fun currentPlatform(): Info {
    trace("macos::current_platform is called")
    val architecture = get()
    val bits =
        architecture.asDeref().map({ arch -> when (arch) {
            "arm64", "x86_64" -> Bitness.X64
            "i386" -> Bitness.X32
            else -> io.github.kotlinmania.osinfo.bitness.get()
        } }).unwrapOrElse(io.github.kotlinmania.osinfo.bitness.get)
    val info = Info.default().copy(osType = Type.Macos, version = version(), bitness = bits, architecture = architecture)
    trace("Returning {:?}", info)
    return info
}

public fun version(): Version =
    when (val matchVal = productVersion()) {
        null -> Version.Unknown
        else -> {
            val value = matchVal
            Version.fromString(value)
        }
    }

public fun productVersionFromFile(): String? {
    val buffer = read("/System/Library/CoreServices/SystemVersion.plist")
    if (buffer is Result.Err<*, *>) {
        warn("Failed to read SystemVersion.plist: {e:?}")
    }
    val buffer1 = (buffer.ok() ?: return null)
    val data = NSData.withBytes(buffer1)
    val format = NSPropertyListFormat.OpenStepFormat
    // SAFETY: Necessary to call native API, exit-code is checked.
    val result = NSPropertyListSerialization.propertyListWithDataOptionsFormatError(data, NSPropertyListMutabilityOptions(0), format)
    if (result is Result.Err<*, *>) {
        warn("Failed to parse SystemVersion.plist: {e:?}")
        return null
    }
    trace("Parsed SystemVersion.plist with format: {format:?}")
    val obj = (result.ok() ?: return null)
    val dict = obj.downcastRef<NSDictionary>()
    if (dict == null) {
        warn("Failed to downcast to NSDictionary")
        return null
    }
    val productVersion = (dict ?: return null).objectForKey(nsString("ProductVersion"))
    if (productVersion == null) {
        warn("Failed to get ProductVersion from NSDictionary")
        return null
    }
    val productVersion1 = (productVersion ?: return null).downcastRef<NSString>().map(NSString::toString)
    if (productVersion1 == null) {
        warn("Failed to downcast ProductVersion to NSString")
        return null
    }
    return productVersion1
}

public fun productVersion(): String? {
    when (val matchVal = productVersionFromFile()) {
        null -> {}
        else -> {
            val version = matchVal
            trace("ProductVersion from SystemVersion.plist: {version:?}")
            return version
        }
    }
    return run {
        val matchVal1 = Command.new("sw_vers").output()
        when (matchVal1) { is Result.Ok<*, *> -> {
            val value = matchVal1.okValue()
            val output = String.fromUtf8Lossy(value.stdout)
            trace("sw_vers command returned {:?}", output)
            parse(output)
        }; is Result.Err<*, *> -> {
            val e = matchVal1.errValue()
            warn("sw_vers command failed with {:?}", e)
            null
        } }
    }
}

public fun parse(swVersOutput: String): String? = Matcher.PrefixedVersion(prefix = "ProductVersion:").indexOf(swVersOutput).takeIf { it >= 0 }
