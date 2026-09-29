EXTRA_PROVIDES:append:ls1028a = " \
    virtual/libgbm \
    virtual/libgles1 \
    virtual/libgles2 \
"

PACKAGES_GBM:ls1028a = "libgbm-imx libgbm-imx-dev"
PACKAGES_VULKAN:ls1028a = "libvulkan-imx libvulkan-imx-dev"

HAS_GBM:ls1028a = "true"
IS_MX8:ls1028a = "1"

RDEPENDS:libegl-imx:append:ls1028a = " libdrm"
RDEPENDS:libgbm-imx:append:ls1028a = " libdrm"

RPROVIDES:${PN}:ls1028a += "imx-gpu-viv"

COMPATIBLE_MACHINE = "(imxfbdev|imxgpu|qoriq)"
