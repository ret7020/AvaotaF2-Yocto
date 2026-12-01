# SPDX-License-Identifier: MIT
SUMMARY = "Bootable SD image for the Avaota F2"
LICENSE = "MIT"

IMAGE_FSTYPES = "wic"
IMAGE_FEATURES = "empty-root-password allow-empty-password allow-root-login"
IMAGE_INSTALL = "packagegroup-core-boot"
IMAGE_LINGUAS = ""
WKS_FILE_DEPENDS = "e2fsprogs-native"

inherit core-image

do_image_wic[depends] += "syterkit:do_deploy opensbi-avaota-f2:do_deploy"
