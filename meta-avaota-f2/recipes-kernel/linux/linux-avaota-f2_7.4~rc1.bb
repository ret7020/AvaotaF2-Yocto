# SPDX-License-Identifier: MIT
SUMMARY = "Linux with Allwinner V861 and Avaota F2 board support"
HOMEPAGE = "https://github.com/RevySR/linux/tree/rv/v861/avaota-f2"
LICENSE = "GPL-2.0-only"
LIC_FILES_CHKSUM = "file://COPYING;md5=6bc538ed5bd9a7fc9398086aedcd7e46"

inherit kernel

SRC_URI = "git://github.com/RevySR/linux.git;protocol=https;branch=rv/v861/avaota-f2 \
           file://defconfig"
SRCREV = "f7846b7c088274039ccb31db19a93ecdd0339b71"

S = "${UNPACKDIR}/${BP}"
LINUX_VERSION = "7.4.0-rc1"
COMPATIBLE_MACHINE = "^avaota-f2-sd$"
