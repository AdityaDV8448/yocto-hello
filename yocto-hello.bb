SUMMARY = "Simple Qt Hello World"
LICENSE = "CLOSED"
SRC_URI = "file://CMakeLists.txt file://src/main.cpp"
S = "${WORKDIR}"
inherit cmake qt5-qmake
DEPENDS += "qtbase"
FILES:${PN} += "${bindir}/yocto-hello"
