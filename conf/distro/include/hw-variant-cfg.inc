# ==========================================================================
# Hardware-specific Configuration for Raspberry Pi
# ==========================================================================

# GPIO Settings
RPI_EXTRA_CONFIG = "gpio-17=ip,pu gpio-27=op"

# Kernel Overlays
RPI_EXTRA_OVERLAYS = "vc4-kms-v3d dtoverlay=vc4-kms-v3d,cma-256"

# Optional Hardware Features
# ENABLE_SPI = "1"
# ENABLE_I2C = "1"
# ENABLE_UART = "1"
# ENABLE_VCHIQ = "1"
