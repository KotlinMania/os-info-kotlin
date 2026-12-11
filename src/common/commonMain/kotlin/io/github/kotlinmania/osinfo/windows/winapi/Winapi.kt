// port-lint: source windows/winapi.rs
package io.github.kotlinmania.osinfo.windows.winapi

import io.github.kotlinmania.osinfo.bitness.Bitness
import io.github.kotlinmania.osinfo.info.Info
import io.github.kotlinmania.osinfo.ostype.Type
import io.github.kotlinmania.osinfo.version.Version
import io.github.kotlinmania.rustlang.core.mem.AddressableLocal
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.RustMutableReference
import io.github.kotlinmania.rustlang.core.mem.UnresolvedTypeLayout
import io.github.kotlinmania.rustlang.core.mem.maybeuninit.MaybeUninit
import io.github.kotlinmania.rustlang.core.mem.sizeOf
import io.github.kotlinmania.rustlang.core.mem.transmuteWithLayouts
import io.github.kotlinmania.rustlang.core.mem.zeroed
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.cast
import io.github.kotlinmania.rustlang.core.ptr.constptr.isNull
import io.github.kotlinmania.rustlang.core.ptr.mutptr.cast
import io.github.kotlinmania.rustlang.core.ptr.mutptr.isNull
import io.github.kotlinmania.rustlang.core.result.Result
import io.github.kotlinmania.rustlang.core.slice.asMutPtr
import io.github.kotlinmania.rustlang.core.slice.asPtr

public fun interface FnCallback {
    public operator fun invoke(arg0: RustMutableReference<Osversioninfoex>): Ntstatus
}

public typealias RtlGetVersion = FnCallback

public typealias Osversioninfoex = Win32.System.SystemInformation.Osversioninfoexw

public open class HKeyWrapper(
    public var value: Hkey,
) : AutoCloseable {
    public var field0: Hkey
        get() = value
        set(v) {
            value = v
        }

    override fun close() {
        this.drop()
    }

    public open fun drop() {
        if (!this.value.isNull()) {
            RegCloseKey(this.value)
        }
    }

    public companion object
}

public fun get(): Info {
    val (version, edition) = version()
    val nativeSystemInfo = nativeSystemInfo()
    return Info.default().copy(osType = Type.Windows, version = version, edition = edition, bitness = bitness(), architecture = architecture(nativeSystemInfo))
}

public fun version(): Pair<Version, String?> =
    when (val matchVal = versionInfo()) {
        null -> Pair(Version.Unknown, null)
        else -> {
            val v = matchVal
            Pair(Version.Semantic(v.dwMajorVersion.toULong(), v.dwMinorVersion.toULong(), v.dwBuildNumber.toULong()), (productName(v) ?: edition(v)))
        }
    }

// According to https://learn.microsoft.com/en-us/windows/win32/api/sysinfoapi/ns-sysinfoapi-systemInfo
// there is a variant for AMD64 CPUs, but it's not defined in generated bindings.
public val PROCESSOR_ARCHITECTURE_ARM64: UShort = 12u.toUShort()

public fun nativeSystemInfo(): SystemInfo {
    val systemInfo: MaybeUninit = MaybeUninit.zeroed(UnresolvedTypeLayout<MaybeUninit>())
    run {
        GetNativeSystemInfo(systemInfo.asMutPtr())
    }
    return systemInfo.assumeInit()
}

public fun architecture(systemInfo: SystemInfo): String? {
    val cpuArchitecture = systemInfo.anonymous.anonymous.wProcessorArchitecture
    return when (cpuArchitecture) {
        PROCESSOR_ARCHITECTURE_AMD64 -> "x86_64"
        PROCESSOR_ARCHITECTURE_IA64 -> "ia64"
        PROCESSOR_ARCHITECTURE_ARM -> "arm"
        PROCESSOR_ARCHITECTURE_ARM64 -> "aarch64"
        PROCESSOR_ARCHITECTURE_INTEL -> "i386"
        else -> null
    }.map(String::toString)
}

public fun bitness(): Bitness {
    // x64 program can only run on x64 Windows.
    return Bitness.X64
}

// Calls the Win32 API function RtlGetVersion to get the OS version information:
// https://msdn.microsoft.com/en-us/library/mt723418(v=vs.85).aspx
public fun versionInfo(): Osversioninfoex? {
    val rtlGetVersion = (getProcAddress("ntdll\u0000".encodeToByteArray().map { it.toUByte() }, "RtlGetVersion\u0000".encodeToByteArray().map { it.toUByte() }) ?: return null)
    val rtlGetVersion1: RtlGetVersion = transmuteWithLayouts<Any?, RtlGetVersion>(rtlGetVersion, UnresolvedTypeLayout<Any?>(), UnresolvedTypeLayout<RtlGetVersion>())
    val localStorageL152C4 = AddressableLocal(Osversioninfoex(), UnresolvedTypeLayout<Osversioninfoex>())
    val info by localStorageL152C4
    info.dwOSVersionInfoSize = sizeOf<Osversioninfoex>(typeLayoutT = UnresolvedTypeLayout<Win32.System.SystemInformation.Osversioninfoexw>()).toUInt()
    return if (rtlGetVersion1(RustMutableReference(localStorageL152C4.asMutPtr(), localStorageL152C4.layout)) == STATUS_SUCCESS) {
        info
    } else {
        null
    }
}

public fun productName(info: Osversioninfoex): String? {
    val subKey = toWide("SOFTWARE\\Microsoft\\Windows NT\\CurrentVersion")
    val key = HKeyWrapper(MutPtr(0L))
    if (RegOpenKeyExW(HKEY_LOCAL_MACHINE, subKey.asPtr(), 0, KEY_READ, key.value) != ERROR_SUCCESS || key.value.isNull()) {
        error("RegOpenKeyExW(HKEY_LOCAL_MACHINE, ...) failed")
        return null
    }
    val isWin11 = info.dwMajorVersion == 10 && info.dwBuildNumber >= 22000
    // Get size of the data.
    val name =
        toWide(if (isWin11) {
            "EditionID"
        } else {
            "ProductName"
        })
    val localStorageL188C4 = AddressableLocal(0, PrimitiveLayouts.I32)
    val dataType by localStorageL188C4
    val localStorageL189C4 = AddressableLocal(0, PrimitiveLayouts.I32)
    var dataSize by localStorageL189C4
    if (RegQueryValueExW(key.value, name.asPtr(), MutPtr(0L), RustMutableReference(localStorageL188C4.asMutPtr(), localStorageL188C4.layout), MutPtr(0L), RustMutableReference(localStorageL189C4.asMutPtr(), localStorageL189C4.layout)) != ERROR_SUCCESS || dataType != REG_SZ || dataSize == 0 || dataSize % 2 != 0) {
        error("RegQueryValueExW failed")
        return null
    }
    // Get the data.
    val data = MutableList(dataSize / 2) { 0u.toUShort() }
    if (RegQueryValueExW(key.value, name.asPtr(), MutPtr(0L), MutPtr(0L), data.asMutPtr().cast(), RustMutableReference(localStorageL189C4.asMutPtr(), localStorageL189C4.layout)) != ERROR_SUCCESS || dataSize != data.size * 2) {
        return null
    }
    // If the data has the REG_SZ, REG_MULTI_SZ or REG_EXPAND_SZ type, the string may not have been
    // stored with the proper terminating null characters.
    when (val matchVal = data.last()) {
        is Some<*> -> {
            data.removeLastOrNull()
        }
        else -> {}
    }
    val value = OsString.fromWide(data.asSlice()).toStringLossy().intoOwned()
    return if (isWin11) {
        "Windows 11 $value"
    } else {
        value
    }
}

public fun toWide(value: String): List<UShort> = OsStr.new(value).encodeWide().chain(0).toMutableList()

// Examines data in the OSVERSIONINFOEX structure to determine the Windows edition:
// https://msdn.microsoft.com/en-us/library/windows/desktop/ms724833(v=vs.85).aspx
public fun edition(versionInfo: Osversioninfoex): String? =
    run {
        val matchVal = Triple(versionInfo.dwMajorVersion, versionInfo.dwMinorVersion, versionInfo.wProductType.toUInt())
        when {
            // Windows 10.
            matchVal.first == 10 && matchVal.second == 0 && matchVal.third == VER_NT_WORKSTATION -> {
                if (versionInfo.dwBuildNumber >= 22000) {
                    "Windows 11"
                } else {
                    "Windows 10"
                }
            }
            matchVal.first == 10 && matchVal.second == 0 -> "Windows Server 2016"
            // Windows Vista, 7, 8 and 8.1.
            matchVal.first == 6 && matchVal.second == 3 && matchVal.third == VER_NT_WORKSTATION -> "Windows 8.1"
            matchVal.first == 6 && matchVal.second == 3 -> "Windows Server 2012 R2"
            matchVal.first == 6 && matchVal.second == 2 && matchVal.third == VER_NT_WORKSTATION -> "Windows 8"
            matchVal.first == 6 && matchVal.second == 2 -> "Windows Server 2012"
            matchVal.first == 6 && matchVal.second == 1 && matchVal.third == VER_NT_WORKSTATION -> "Windows 7"
            matchVal.first == 6 && matchVal.second == 1 -> "Windows Server 2008 R2"
            matchVal.first == 6 && matchVal.second == 0 && matchVal.third == VER_NT_WORKSTATION -> "Windows Vista"
            matchVal.first == 6 && matchVal.second == 0 -> "Windows Server 2008"
            // Windows 2000, Home Server, 2003 Server, 2003 R2 Server, XP and XP Professional x64.
            matchVal.first == 5 && matchVal.second == 1 -> "Windows XP"
            matchVal.first == 5 && matchVal.second == 0 -> "Windows 2000"
            matchVal.first == 5 && matchVal.second == 2 && GetSystemMetrics(SM_SERVERR2) == 0 -> {
                val info: SystemInfo = MaybeUninit.zeroed(UnresolvedTypeLayout<SystemInfo>()).assumeInit()
                GetSystemInfo(info)
                if (Into.into(versionInfo.wSuiteMask) and VER_SUITE_WH_SERVER == VER_SUITE_WH_SERVER) {
                    "Windows Home Server"
                } else if (versionInfo.wProductType == VER_NT_WORKSTATION.toUByte() && info.anonymous.anonymous.wProcessorArchitecture == PROCESSOR_ARCHITECTURE_AMD64) {
                    "Windows XP Professional x64 Edition"
                } else {
                    "Windows Server 2003"
                }
            }
            else -> null
        }
    }.map(String::toString)

public fun getProcAddress(module: List<UByte>, proc: List<UByte>): Option {
    check((module.last() ?: error("Empty module name")) == 0) { "Module name should be zero-terminated" }
    check((proc.last() ?: error("Empty procedure name")) == 0) { "Procedure name should be zero-terminated" }
    val handle = GetModuleHandleA(module.asPtr())
    if (handle.isNull()) {
        error("GetModuleHandleA({}) failed", String.fromUtf8Lossy(module))
        return null
    }
    return GetProcAddress(handle, proc.asPtr())
}
