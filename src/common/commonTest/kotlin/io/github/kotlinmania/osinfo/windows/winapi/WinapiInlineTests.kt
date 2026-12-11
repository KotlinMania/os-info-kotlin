// port-lint: tests windows/winapi.rs
package io.github.kotlinmania.osinfo.windows.winapi

import io.github.kotlinmania.osinfo.bitness.Bitness
import io.github.kotlinmania.osinfo.ostype.Type

public class WinapiInlineTests {
    @kotlin.test.Test
    public fun version() {
        val info = get()
        check(Type.Windows == info.osType())
    }

    @kotlin.test.Test
    public fun getVersionInfo() {
        val version = versionInfo()
        check(version != null)
    }

    @kotlin.test.Test
    public fun getEdition() {
        val testData = listOf(listOf(10, 0, 0, "Windows Server 2016"), listOf(6, 3, VER_NT_WORKSTATION, "Windows 8.1"), listOf(6, 3, 0, "Windows Server 2012 R2"), listOf(6, 2, VER_NT_WORKSTATION, "Windows 8"), listOf(6, 2, 0, "Windows Server 2012"), listOf(6, 1, VER_NT_WORKSTATION, "Windows 7"), listOf(6, 1, 0, "Windows Server 2008 R2"), listOf(6, 0, VER_NT_WORKSTATION, "Windows Vista"), listOf(6, 0, 0, "Windows Server 2008"), listOf(5, 1, 0, "Windows XP"), listOf(5, 1, 1, "Windows XP"), listOf(5, 1, 100, "Windows XP"), listOf(5, 0, 0, "Windows 2000"), listOf(5, 0, 1, "Windows 2000"), listOf(5, 0, 100, "Windows 2000"))
        val info = versionInfo()!!
        for ((major, minor, productType, expectedEdition) in testData) {
            info.dwMajorVersion = major
            info.dwMinorVersion = minor
            info.wProductType = productType.toUByte()
            val edition = edition(info)!!
            check(edition == expectedEdition)
        }
    }

    @kotlin.test.Test
    public fun getBitness() {
        val b = bitness()
        check(b != Bitness.Unknown)
    }

    @kotlin.test.Test
    public fun emptyModuleName() {
        val panic = kotlin.test.assertFails(block = fun() {
            getProcAddress("".encodeToByteArray().map { it.toUByte() }, "RtlGetVersion\u0000".encodeToByteArray().map { it.toUByte() })
        })
        kotlin.test.assertTrue(panic.message?.contains("Empty module name") == true)
    }

    @kotlin.test.Test
    public fun nonZeroTerminatedModuleName() {
        val panic = kotlin.test.assertFails(block = fun() {
            getProcAddress("ntdll".encodeToByteArray().map { it.toUByte() }, "RtlGetVersion\u0000".encodeToByteArray().map { it.toUByte() })
        })
        kotlin.test.assertTrue(panic.message?.contains("Module name should be zero-terminated") == true)
    }

    @kotlin.test.Test
    public fun emptyProcName() {
        val panic = kotlin.test.assertFails(block = fun() {
            getProcAddress("ntdll\u0000".encodeToByteArray().map { it.toUByte() }, "".encodeToByteArray().map { it.toUByte() })
        })
        kotlin.test.assertTrue(panic.message?.contains("Empty procedure name") == true)
    }

    @kotlin.test.Test
    public fun nonZeroTerminatedProcName() {
        val panic = kotlin.test.assertFails(block = fun() {
            getProcAddress("ntdll\u0000".encodeToByteArray().map { it.toUByte() }, "RtlGetVersion".encodeToByteArray().map { it.toUByte() })
        })
        kotlin.test.assertTrue(panic.message?.contains("Procedure name should be zero-terminated") == true)
    }

    @kotlin.test.Test
    public fun procAddress() {
        val address = getProcAddress("ntdll\u0000".encodeToByteArray().map { it.toUByte() }, "RtlGetVersion\u0000".encodeToByteArray().map { it.toUByte() })
        check(address != null)
    }

    @kotlin.test.Test
    public fun getArchitecture() {
        val cpuTypes: List<Pair<UShort, String?>> = listOf(Pair(PROCESSOR_ARCHITECTURE_AMD64, "x86_64".toOwned()), Pair(PROCESSOR_ARCHITECTURE_ARM, "arm".toOwned()), Pair(PROCESSOR_ARCHITECTURE_ARM64, "aarch64".toOwned()), Pair(PROCESSOR_ARCHITECTURE_IA64, "ia64".toOwned()), Pair(PROCESSOR_ARCHITECTURE_INTEL, "i386".toOwned()), Pair(0xffff, null))
        val nativeInfo = nativeSystemInfo()
        for (cpuType in cpuTypes) {
            nativeInfo.anonymous.anonymous.wProcessorArchitecture = cpuType.first
            check(architecture(nativeInfo) == cpuType.second)
        }
    }

    @kotlin.test.Test
    public fun getProductName() {
        val version = (versionInfo() ?: error("version_info() failed"))
        val edition = (productName(version) ?: error("edition() failed"))
        check(!edition.isEmpty())
    }

    @kotlin.test.Test
    public fun toWideStr() {
        val data = listOf(Pair("", listOf(0x0000).asRef()), Pair("U", listOf(0x0055, 0x0000)), Pair("你好", listOf(0x4F60, 0x597D, 0x0000)))
        for ((s, expected) in data) {
            val wide = toWide(s)
            check(wide == expected)
        }
    }
}
