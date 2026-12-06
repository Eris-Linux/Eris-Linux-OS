DESCRIPTION = "Eris-Linux REST API between containers and host."
LICENSE = "LGPL-2.0-only"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/LGPL-2.0-only;md5=9427b8ccf5cf3df47c29110424c9641a"


SRC_URI = "                   \
  file://addsnprintf.c        \
  file://addsnprintf.h        \
  file://contact-rest-api.c   \
  file://contact-rest-api.h   \
  file://container-rest-api.c \
  file://container-rest-api.h \
  file://eris-rest-api.c      \
  file://eris-rest-api.h      \
  file://gpio-rest-api.c      \
  file://gpio-rest-api.h      \
  file://net-rest-api.c       \
  file://net-rest-api.h       \
  file://reboot-rest-api.c    \
  file://reboot-rest-api.h    \
  file://sbom-rest-api.c      \
  file://sbom-rest-api.h      \
  file://system-rest-api.c    \
  file://system-rest-api.h    \
  file://time-rest-api.c      \
  file://time-rest-api.h      \
  file://watchdog-rest-api.c  \
  file://watchdog-rest-api.h  \
  file://Makefile             \
  file://start-${BPN}         \
  file://${BPN}.service       \
"

DEPENDS += "libgpiod"
DEPENDS += "libmicrohttpd"
DEPENDS += "util-linux-libuuid"

S = "${UNPACKDIR}"

inherit update-rc.d
INITSCRIPT_NAME = "start-${BPN}"
INITSCRIPT_PARAMS = "start 19 5 ."

inherit systemd
SYSTEMD_SERVICE:${PN} += "${BPN}.service"

do_compile() {
	oe_runmake
}

do_install() {
	install -d ${D}${sysconfdir}/init.d
	install -m 0755 ${UNPACKDIR}/start-${BPN} ${D}${sysconfdir}/init.d/

	install -d ${D}/${systemd_system_unitdir}
	install -m 0644 ${UNPACKDIR}/${BPN}.service ${D}/${systemd_system_unitdir}/

	install -d ${D}${sbindir}
	install -m 0755 ${UNPACKDIR}/${BPN}  ${D}${sbindir}
}

FILES:${PN} += "${systemd_system_unitdir}/${BPN}.service"
