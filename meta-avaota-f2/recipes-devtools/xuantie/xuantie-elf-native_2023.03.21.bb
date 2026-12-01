# SPDX-License-Identifier: MIT
SUMMARY = "XuanTie RISC-V bare-metal compiler for the SyterKit SPL"
HOMEPAGE = "https://github.com/XUANTIE-RV/xuantie-gnu-toolchain"
LICENSE = "GPL-2.0-only & GPL-3.0-only & GPL-3.0-with-GCC-exception & BSD-3-Clause"
LIC_FILES_CHKSUM = "\
    file://${COMMON_LICENSE_DIR}/GPL-2.0-only;md5=801f80980d171dd6425610833a22dbe6 \
    file://${COMMON_LICENSE_DIR}/GPL-3.0-only;md5=c79ff39f19dfec6d293b95dea7b07891 \
    file://${COMMON_LICENSE_DIR}/GPL-3.0-with-GCC-exception;md5=aef5f35c9272f508be848cd99e0151df \
    file://${COMMON_LICENSE_DIR}/BSD-3-Clause;md5=550794465ba0ec5312d6919e203a55f9 \
"

SRC_URI = "https://github.com/XUANTIE-RV/xuantie-gnu-toolchain/releases/download/${PV}/riscv64-elf-ubuntu-20.04-nightly-${PV}-nightly.tar.gz"
SRC_URI[sha256sum] = "66352ce9dc27e805591cd4172af49e6a27dc448eeac0885cfd57255c99c79064"

S = "${UNPACKDIR}/riscv"

inherit native

COMPATIBLE_HOST = "x86_64.*-linux"
INHIBIT_SYSROOT_STRIP = "1"

do_install() {
    install -d ${D}${libexecdir}/xuantie-elf
    cp -a ${S}/. ${D}${libexecdir}/xuantie-elf/
}
