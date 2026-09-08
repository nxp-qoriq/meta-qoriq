SUMMARY = "A flexible distro installer bash script"
LICENSE = "BSD-3-Clause"
LIC_FILES_CHKSUM = "file://flex-installer;beginline=1;endline=9;md5=f71cfcd2ef6de910dc405a7423dc07d9"

S = "${UNPACKDIR}"

SRC_URI = "file://flex-installer"

inherit deploy

do_configure[noexc] = "1"
do_compile[noexec] = "1"

do_install() {
    install -d ${D}${bindir}
    install -m 0755 ${UNPACKDIR}/flex-installer ${D}${bindir}
}

do_deploy() {
    install -d ${DEPLOY_DIR_IMAGE}
    install -m 0755 ${UNPACKDIR}/flex-installer ${DEPLOY_DIR_IMAGE}/flex-installer
}
addtask deploy after do_install before do_build

RDEPENDS:${PN} += "bash"

COMPATIBLE_MACHINE = "(qoriq)"
