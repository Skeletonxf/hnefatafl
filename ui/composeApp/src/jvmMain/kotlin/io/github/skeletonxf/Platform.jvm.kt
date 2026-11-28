package io.github.skeletonxf

class JVMPlatform: Platform {
    override val name: String = "Java ${System.getProperty("java.version")}"
    override val headerAlignment = HeaderAlignment.Center
    // We don't have debug/release variants on the JVM in the same way as for Android
    // so this will need an alternative implementation.
    override val loggingEnabled = true
}

actual fun getPlatform(): Platform = JVMPlatform()
