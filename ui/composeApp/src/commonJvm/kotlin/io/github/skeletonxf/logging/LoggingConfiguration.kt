package io.github.skeletonxf.logging

import io.github.skeletonxf.getPlatform

data object LoggingConfiguration {
    fun setup(): ForestLogger? {
        if (!getPlatform().loggingEnabled) {
            return null
        }
        Log.add(PrintLogger())
        val forest = ForestLogger()
        Log.add(forest)
        return forest
    }
}
