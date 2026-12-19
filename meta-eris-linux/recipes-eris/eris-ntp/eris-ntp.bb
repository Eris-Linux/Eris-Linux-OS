SUMMARY = "Eris Linux NTP service"
LICENSE = "LGPL-2.1-only"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/${LICENSE};md5=1a6d268fd218675ffea8be556788b780"

SRC_URI += "file://${BPN}"
SRC_URI += "file://start-${BPN}"
SRC_URI += "file://${BPN}.service"

inherit update-rc.d
INITSCRIPT_NAME = "start-${BPN}"
INITSCRIPT_PARAMS = "start 4 5 ."

# GNU timeout bounds a stalled query, including DNS and clock convergence.
RDEPENDS:${PN} += "busybox coreutils"

inherit systemd
SYSTEMD_SERVICE:${PN} += "${BPN}.service"

S = "${UNPACKDIR}"

do_install() {
	install -d ${D}${sysconfdir}/init.d
	install -m 0755 ${UNPACKDIR}/start-${BPN} ${D}${sysconfdir}/init.d/

	install -d ${D}/${systemd_system_unitdir}
	install -m 0644 ${UNPACKDIR}/${BPN}.service ${D}/${systemd_system_unitdir}/

	install -d ${D}${sbindir}
	install -m 0755 ${UNPACKDIR}/${BPN} ${D}${sbindir}/
}

FILES:${PN} += "${systemd_system_unitdir}/${BPN}.service"
