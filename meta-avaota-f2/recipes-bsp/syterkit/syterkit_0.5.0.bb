# SPDX-License-Identifier: MIT
SUMMARY = "Avaota F2 SyterKit SD SPL"
HOMEPAGE = "https://github.com/YuzukiHD/SyterKit"
LICENSE = "GPL-2.0-or-later"
LIC_FILES_CHKSUM = "file://LICENSE;md5=b234ee4d69f5fce4486a80fdaf4a4263"

SRC_URI = "git://github.com/YuzukiHD/SyterKit.git;protocol=https;branch=main \
           file://0001-riscv-allow-overriding-c907-rv64-flags.patch \
           file://0002-avaota-f2-sd-boot.patch"
SRCREV = "61ac087b0ffdb82a7e6a5bf868948df14af381ca"

INHIBIT_DEFAULT_DEPS = "1"
DEPENDS = "xuantie-elf-native bison-native flex-native"
COMPATIBLE_MACHINE = "^avaota-f2-sd$"
PACKAGE_ARCH = "${MACHINE_ARCH}"

inherit deploy nopackages

B = "${WORKDIR}/build"

# This compiler supports the T-Head instructions used by SyterKit and its DDR
# code. Its C906 target generates compatible scalar code for the C907.
EXTRA_OEMAKE = 'O=${B} HOSTCC="${BUILD_CC}" \
                CROSS_COMPILE=${RECIPE_SYSROOT_NATIVE}${libexecdir}/xuantie-elf/bin/riscv64-unknown-elf- \
                C907_RV64_FLAGS="-mcpu=c906fd -mtune=c906"'

do_configure() {
    oe_runmake -C ${S} avaota-f2_sd_boot_defconfig
}

do_compile() {
    unset CC AR LD NM OBJCOPY OBJDUMP SIZE CFLAGS CPPFLAGS LDFLAGS
    oe_runmake -C ${S}
}

do_deploy() {
    install -Dm0644 ${B}/build/avaota-f2/app_sram/sd_boot/sd_boot_card.bin \
        ${DEPLOYDIR}/avaota-f2-spl.bin
}

addtask deploy after do_compile before do_build
