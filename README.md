# Avaota F2 Yocto BSP

This image boots the Avaota F2 from microSD to a BusyBox login on UART0
(`115200 8N1`). At the `login:` prompt, enter `root` with no password.
The build uses Yocto Wrynose 6.0.4, Linux 7.4-rc1 with Allwinner V861 support,
and glibc.

## Build

Run from the project root on an x86-64 Linux host with Docker and
`kas-container` 5.5.

```sh
KAS_CONTAINER_ENGINE=docker \
KAS_CONTAINER_IMAGE=ghcr.io/siemens/kas/kas@sha256:4b210b0be3c887875973c4f4c35470b4ecf3edd2346c9de1bdd33feae5b86e94 \
kas-container build kas/avaota-f2.yml
```

The build writes `avaota-f2-image-avaota-f2-sd.rootfs.wic` to
`build/tmp/deploy/images/avaota-f2-sd/`. Write the image to the whole microSD
device.

## Boot sequence

Wic places the SyterKit eGON SPL at 8 KiB and OpenSBI `FW_PAYLOAD` at 128 KiB.
The SPL initializes 128 MiB of DDR, reads the payload one sector at a time,
and verifies its CRC32. The standard `mkimage` header provides the payload size
and checksums. OpenSBI hands the DTB to Linux.

Wic places the ext4 partition after the boot components. Linux waits for
`PARTUUID=a0f20001-01` (`mmcblk0p1`), mounts it read-write, and starts BusyBox
`/sbin/init`. Files written to the root filesystem are stored on microSD.

## Hardware validation

The Avaota F2 with 128 MiB of DDR booted from microSD with an ext4 root
filesystem. Linux also read back the entire image from microSD during the
earlier initramfs bring-up.

## Sources and artifacts

`kas/` pins the Yocto revisions. `meta-avaota-f2/` contains the board
configuration, recipes, and patches. BitBake fetches the pinned upstream
sources, so the build requires neither local SyterKit and OpenSBI checkouts
nor a factory firmware image.

Built images, logs, the NOR backup, and local debug checkouts are kept
outside the repository history.
