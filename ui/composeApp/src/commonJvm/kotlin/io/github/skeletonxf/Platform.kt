package io.github.skeletonxf

enum class HeaderAlignment {
    Left, Center
}

interface Platform {
    val name: String
    val headerAlignment: HeaderAlignment
    val loggingEnabled: Boolean
}

expect fun getPlatform(): Platform