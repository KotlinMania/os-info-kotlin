# Immediate Actions - High-Value Files

Based on AST analysis, here are the concrete next steps.

## Summary

- **Files Present:** 10/26 (38.5%)
- **Function parity:** 45/198 matched (target 79) — 22.7%
- **Class/type parity:** 11/12 matched (target 90) — 91.7%
- **Combined symbol parity:** 56/210 matched (target 169) — 26.7%
- **Average inline-code cosine:** 0.18 (function body across 10 matched files)
- **Average documentation cosine:** 0.57 (doc text across 10 matched files)
- **Cheat-zeroed Files:** 0
- **Critical Issues:** 10 files with <0.60 function similarity
- **Needs Review:** 0 files with 0.60-0.84 function similarity
- **Excellent:** 0 files with >=0.85 function similarity

## Priority 1: Fix Incomplete High-Dependency Files

No incomplete high-dependency files detected.

## Priority 2: Port Missing High-Value Files

Critical missing files (>10 dependencies):

No missing high-value files detected.

## Detailed Work Items

Every matched file is listed below with function and type symbol parity.

### 1. info

- **Target:** `info.Info`
- **Similarity:** 0.12
- **Dependents:** 1
- **Priority Score:** 1041508.8
- **Functions:** 10/14 matched (target 11)
- **Missing functions:** `unknown`, `with_type`, `default`, `display`
- **Types:** 1/1 matched
- **Missing types:** _none_
- **Tests:** 0/4 matched

### 2. linux.lsb_release

- **Target:** `lsbrelease.LsbRelease`
- **Similarity:** 0.01
- **Dependents:** 0
- **Priority Score:** 687209.9
- **Functions:** 3/71 matched (target 3)
- **Missing functions:** `debian`, `alpaquita`, `altlinux`, `aosc`, `arch`, `artix`, `fedora`, `kali_2023_2`, `ubuntu`, `mint`, `nixos`, `nobara`, `uos`, `amazon1`, `amazon2`, `redhat_enterprise_8`, `redhat_enterprise_7`, `redhat_enterprise_6`, `suse_enterprise_15_1`, `suse_enterprise_12_5`, `open_suse_15_1`, `oracle_linux_7_5`, `oracle_linux_8_1`, `pop_os_20_04_lts`, `solus_4_1`, `manjaro`, `manjaro_arm`, `mariner`, `endeavouros`, `ultramarine`, `void_linux`, `raspbian`, `cachyos`, `pikaos`, `file`, `alpaquita_file`, `alt_file`, `aosc_file`, `arch_file`, `artix_file`, `fedora_file`, `kali_2023_2_file`, `ubuntu_file`, `mint_file`, `nixos_file`, `nobara_file`, `uos_file`, `amazon1_file`, `amazon2_file`, `rhel8_file`, `rhel7_file`, `rhel6_file`, `suse_enterprise15_1_file`, `suse_enterprise12_5_file`, `raspberry_os_file`, `open_suse_15_1_file`, `oracle_server_linux_7_5_file`, `oracle_server_linux_8_1_file`, `pop_os_20_04_lts_file`, `solus_4_1_file`, `manjaro_19_0_2_file`, `manjaro_arm_24_04`, `mariner_file`, `endeavouros_file`, `ultramarine_file`, `void_file`, `cachyos_file`, `pikaos_file`
- **Types:** 1/1 matched
- **Missing types:** _none_
- **Tests:** 0/68 matched

### 3. linux.file_release

- **Target:** `filerelease.FileRelease`
- **Similarity:** 0.02
- **Dependents:** 0
- **Priority Score:** 505409.8
- **Functions:** 3/53 matched (target 4)
- **Missing functions:** `almalinux_9_0_release`, `alpaquita_os_release`, `alpine_3_12_os_release`, `alpine_release`, `alt_p11_os_release`, `amazon_1_os_release`, `amazon_2_os_release`, `aosc_os_release`, `arch_os_release`, `archarm_os_release`, `artix_os_release`, `bluefin_os_release`, `instant_os_release`, `centos_7_os_release`, `centos_stream_os_release`, `centos_release`, `centos_release_unknown`, `debian_11_os_release`, `fedora_32_os_release`, `fedora_35_os_release`, `fedora_release`, `fedora_release_unknown`, `kali_2023_2_os_release`, `manjaro_arm_release`, `mariner_release`, `mariner_release_unknown`, `mint_os_release`, `nixos_os_release`, `nobara_os_release`, `uos_os_release`, `none_invalid_os_release`, `none_no_release`, `none_no_path`, `opencloudos_os_release`, `openeuler_os_release`, `opensuse_tumbleweed_os_release`, `oracle_linux_os_release`, `rhel_8_os_release`, `rhel_7_os_release`, `redhat_release`, `redhat_release_unknown`, `rocky_9_2_release`, `suse_12_os_release`, `suse_15_os_release`, `ubuntu_os_release`, `ultramarine_os_release`, `void_os_release`, `cachy_os_release`, `pika_os_release`, `release_info_debug`
- **Types:** 1/1 matched (target 3)
- **Missing types:** _none_
- **Tests:** 0/50 matched

### 4. windows.winapi

- **Target:** `winapi.Winapi`
- **Similarity:** 0.17
- **Dependents:** 0
- **Priority Score:** 142808.3
- **Functions:** 11/24 matched (target 12)
- **Missing functions:** `bitness`, `version`, `get_version_info`, `get_edition`, `get_bitness`, `empty_module_name`, `non_zero_terminated_module_name`, `empty_proc_name`, `non_zero_terminated_proc_name`, `proc_address`, `get_architecture`, `get_product_name`, `to_wide_str`
- **Types:** 3/4 matched
- **Missing types:** `IsWow64`
- **Tests:** 0/12 matched

### 5. bitness

- **Target:** `bitness.Bitness`
- **Similarity:** 0.06
- **Dependents:** 0
- **Priority Score:** 60909.4
- **Functions:** 2/8 matched (target 12)
- **Missing functions:** `get`, `get`, `get`, `get`, `get_bitness`, `display`
- **Types:** 1/1 matched (target 4)
- **Missing types:** _none_
- **Tests:** 0/2 matched

### 6. version

- **Target:** `version.Version`
- **Similarity:** 0.20
- **Dependents:** 0
- **Priority Score:** 40908.0
- **Functions:** 4/8 matched (target 5)
- **Missing functions:** `parse_semantic_version`, `from_string`, `default`, `display`
- **Types:** 1/1 matched (target 5)
- **Missing types:** _none_
- **Tests:** 0/4 matched

### 7. matcher

- **Target:** `matcher.Matcher`
- **Similarity:** 0.21
- **Dependents:** 0
- **Priority Score:** 40907.9
- **Functions:** 4/8 matched (target 4)
- **Missing functions:** `trimmed`, `prefixed_word`, `prefixed_version`, `key_value`
- **Types:** 1/1 matched (target 5)
- **Missing types:** _none_
- **Tests:** 0/4 matched

### 8. os_type

- **Target:** `ostype.OsType`
- **Similarity:** 0.23
- **Dependents:** 0
- **Priority Score:** 20507.7
- **Functions:** 2/4 matched (target 12)
- **Missing functions:** `default`, `display`
- **Types:** 1/1 matched (target 60)
- **Missing types:** _none_
- **Tests:** 0/2 matched

### 9. uname

- **Target:** `uname.Uname`
- **Similarity:** 0.43
- **Dependents:** 0
- **Priority Score:** 10705.7
- **Functions:** 5/6 matched (target 15)
- **Missing functions:** `uname_nonempty`
- **Types:** 1/1 matched (target 7)
- **Missing types:** _none_
- **Tests:** 0/1 matched

### 10. architecture

- **Target:** `architecture.Architecture`
- **Similarity:** 0.36
- **Dependents:** 0
- **Priority Score:** 10206.4
- **Functions:** 1/2 matched (target 1)
- **Missing functions:** `uname_nonempty`
- **Types:** 0/0 matched
- **Missing types:** _none_
- **Tests:** 0/1 matched

## Success Criteria

For each file to be considered "complete":
- **Similarity ≥ 0.85** (Excellent threshold)
- All public APIs ported
- All tests ported
- Documentation ported
- port-lint header present

## Reexport / Wiring Modules

These files match `reexport_modules` patterns in `.ast_distance_config.json`. They are filtered out of
normal priority and missing-file ladders because they are wiring
modules, not direct logic ports. Consult them for call-site routing;
do not treat them as the next implementation target by default.

### Missing

| Source | Expected target | Deps | Source path | Expected path |
|--------|-----------------|------|-------------|---------------|
| `aix.mod` | `aix.Mod` | 0 | `aix/mod.rs` | `aix/Mod.kt` |
| `android.mod` | `android.Mod` | 0 | `android/mod.rs` | `android/Mod.kt` |
| `cygwin.mod` | `cygwin.Mod` | 0 | `cygwin/mod.rs` | `cygwin/Mod.kt` |
| `dragonfly.mod` | `dragonfly.Mod` | 0 | `dragonfly/mod.rs` | `dragonfly/Mod.kt` |
| `emscripten.mod` | `emscripten.Mod` | 0 | `emscripten/mod.rs` | `emscripten/Mod.kt` |
| `freebsd.mod` | `freebsd.Mod` | 0 | `freebsd/mod.rs` | `freebsd/Mod.kt` |
| `illumos.mod` | `illumos.Mod` | 0 | `illumos/mod.rs` | `illumos/Mod.kt` |
| `ios.mod` | `ios.Mod` | 0 | `ios/mod.rs` | `ios/Mod.kt` |
| `lib` | `Lib` | 0 | `lib.rs` | `Lib.kt` |
| `linux.mod` | `linux.Mod` | 0 | `linux/mod.rs` | `linux/Mod.kt` |
| `macos.mod` | `macos.Mod` | 0 | `macos/mod.rs` | `macos/Mod.kt` |
| `netbsd.mod` | `netbsd.Mod` | 0 | `netbsd/mod.rs` | `netbsd/Mod.kt` |
| `openbsd.mod` | `openbsd.Mod` | 0 | `openbsd/mod.rs` | `openbsd/Mod.kt` |
| `redox.mod` | `redox.Mod` | 0 | `redox/mod.rs` | `redox/Mod.kt` |
| `unknown.mod` | `unknown.Mod` | 0 | `unknown/mod.rs` | `unknown/Mod.kt` |
| `windows.mod` | `windows.Mod` | 0 | `windows/mod.rs` | `windows/Mod.kt` |

