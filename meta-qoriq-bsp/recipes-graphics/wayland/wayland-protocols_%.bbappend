# Overrides for QorIQ
SRC_URI:append:qoriq:class-target = " ${NXP_PATCHES}"

# override the effect of "inherit allarch"
python allarch_package_arch_handler:prepend:qoriq:class-target () {
    return
}

PACKAGE_ARCH:qoriq:class-target = "${MACHINE_SOCARCH}"
