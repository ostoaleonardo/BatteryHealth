package com.monospace.battery.ui.theme

import androidx.compose.animation.core.spring
import androidx.compose.material3.MotionScheme
import com.monospace.battery.core.constants.MotionConstants

internal object NoBounceMotionScheme : MotionScheme by MotionScheme.expressive() {
    override fun <T> defaultSpatialSpec() = spring<T>(
        dampingRatio = MotionConstants.NO_BOUNCE_DAMPING,
        stiffness = MotionConstants.DEFAULT_SPATIAL_STIFFNESS
    )

    override fun <T> fastSpatialSpec() = spring<T>(
        dampingRatio = MotionConstants.NO_BOUNCE_DAMPING,
        stiffness = MotionConstants.FAST_SPATIAL_STIFFNESS
    )

    override fun <T> slowSpatialSpec() = spring<T>(
        dampingRatio = MotionConstants.NO_BOUNCE_DAMPING,
        stiffness = MotionConstants.SLOW_SPATIAL_STIFFNESS
    )
}
