# Copyright 2025-2026 NXP
require recipes-security/optee-qoriq/optee-client.nxp.inc

OPTEE_CLIENT_BRANCH = "lf-6.18.54_2.2.0"
SRCREV = "${AUTOREV}"
PV:append = "+git"
