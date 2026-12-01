# SPDX-License-Identifier: MIT
SUMMARY = "Allwinner V861 OpenSBI with the Avaota F2 Linux payload"
HOMEPAGE = "https://github.com/YuzukiHD/opensbi"
LICENSE = "BSD-2-Clause"
LIC_FILES_CHKSUM = "file://COPYING.BSD;md5=42dd9555eb177f35150cf9aa240b61e5"

SRC_URI = "git://github.com/YuzukiHD/opensbi.git;protocol=https;branch=sun252i-v861 \
           file://0001-sun252i-v861-cache-operations.patch \
           file://0002-sun252i-v861-enable-8250-console.patch"
SRCREV = "c1ea219a901ff309e88e99c4b4e66ef9a55548de"

INHIBIT_DEFAULT_DEPS = "1"
DEPENDS = "virtual/cross-cc virtual/cross-binutils u-boot-mkimage-native"
COMPATIBLE_MACHINE = "^avaota-f2-sd$"
PACKAGE_ARCH = "${MACHINE_ARCH}"

inherit deploy kernel-artifact-names nopackages python3native

B = "${WORKDIR}/build"
FW_LOAD_ADDR = "0x40f80000"

# The kernel entry is 0x41000000. Copy the DTB outside OpenSBI's PMP region.
EXTRA_OEMAKE = "O=${B} CROSS_COMPILE=${TARGET_PREFIX} REPRODUCIBLE=y \
    PLATFORM=generic PLATFORM_DEFCONFIG=sun252i_v861_defconfig \
    FW_TEXT_START=${FW_LOAD_ADDR} FW_DYNAMIC=n FW_JUMP=n FW_PAYLOAD=y \
    FW_PAYLOAD_OFFSET=0x80000 FW_PAYLOAD_FDT_OFFSET= FW_PAYLOAD_FDT_ADDR=0x40e00000 \
    FW_PAYLOAD_PATH=${DEPLOY_DIR_IMAGE}/Image-${KERNEL_IMAGE_LINK_NAME}${KERNEL_IMAGE_BIN_EXT} \
    FW_FDT_PATH=${DEPLOY_DIR_IMAGE}/sun252i-v861-avaota-f2-${KERNEL_DTB_LINK_NAME}.dtb"

do_compile[depends] += "virtual/kernel:do_deploy"

do_compile() {
    unset CFLAGS CPPFLAGS LDFLAGS
    oe_runmake -C ${S}
}

do_deploy() {
    payload="${B}/platform/generic/firmware/fw_payload.bin"
    test "$(stat -c %s "$payload")" -le 33554432 || bbfatal "Payload exceeds the SPL's 32 MiB limit"
    mkimage -A riscv -O opensbi -T firmware -C none \
        -a ${FW_LOAD_ADDR} -e ${FW_LOAD_ADDR} -n "Avaota F2 OpenSBI + Linux" \
        -d "$payload" ${DEPLOYDIR}/avaota-f2-boot.uimg
}

addtask deploy after do_compile before do_build
