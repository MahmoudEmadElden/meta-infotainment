# Recipe created by recipetool
# This is the basis of a recipe and may need further editing in order to be fully functional.
# (Feel free to remove these comments when editing.)

# Unable to find any files that looked like license statements. Check the accompanying
# documentation and source headers and set LICENSE and LIC_FILES_CHKSUM accordingly.
#
# NOTE: LICENSE is being set to "CLOSED" to allow you to at least start building - if
# this is not accurate with respect to the licensing of the software being built (it
# will not be in most cases) you must specify the correct value before using this
# recipe for anything other than initial testing/development!
LICENSE = "CLOSED"
LIC_FILES_CHKSUM = ""

SRC_URI = "git://github.com/MSM8080/msm-project.git;protocol=https;branch=v.1.0"
# Modify these as desired
PV = "1.0+git${SRCPV}"
SRCREV = "c61270cc913f14d97ee414dba6f557f6ea78ad89"

S = "${WORKDIR}/git"

# NOTE: unable to map the following CMake package dependencies: Qt6
inherit qt6-cmake systemd
DEPENDS:append = " qtbase qttools qtdeclarative-native qtwayland qtquick3d qtmultimedia qtsvg qtcharts cups qtserialport"
RDEPENDS:${PN} = " qtbase qttools qtdeclarative qtwayland qtquick3d qtmultimedia qtsvg qtcharts cups qtserialport python3"

# Specify any options you want to pass to cmake using EXTRA_OECMAKE:
EXTRA_OECMAKE = ""
do_install() {
    # Install the compiled C++ binary
    install -d ${D}${bindir}
    install -m 0755 ${B}/appmsm_project ${D}${bindir}/appmsm_project

    # Copy QML files if any
    install -d ${D}${datadir}/msm-project
    cp -r ${S}/*.qml ${D}${datadir}/msm-project/ || true

    # Install Python and C++ apps if they exist in repo
    if [ -f ${S}/my_python_app.py ]; then
        install -m 0755 ${S}/my_python_app.py ${D}${bindir}/my_python_app.py
    fi

    if [ -f ${S}/my_cpp_app ]; then
        install -m 0755 ${S}/my_cpp_app ${D}${bindir}/my_cpp_app
    fi

    # Install launcher script
    install -m 0755 ${WORKDIR}/msm-launcher.sh ${D}${bindir}/msm-launcher.sh

    # Install systemd service
    install -d ${D}${systemd_unitdir}/system
    install -m 0644 ${WORKDIR}/msm-project.service ${D}${systemd_unitdir}/system/msm-project.service
}

FILES:${PN} += " \
    ${datadir}/msm-project \
    ${systemd_unitdir}/system/msm-project.service \
"

SYSTEMD_SERVICE:${PN} = "msm-project.service"
SYSTEMD_AUTO_ENABLE:${PN} = "enable"
