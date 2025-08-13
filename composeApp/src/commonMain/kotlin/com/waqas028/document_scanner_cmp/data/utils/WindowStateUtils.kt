package com.waqas028.document_scanner_cmp.data.utils

import androidx.compose.material3.adaptive.HingeInfo
import androidx.compose.ui.geometry.Rect
import kotlin.contracts.ExperimentalContracts
import kotlin.contracts.contract

/**
 * Information about the posture of the device
 */
sealed interface DevicePosture {
    data object NormalPosture : DevicePosture

    data class BookPosture(
        val hingePosition: Rect
    ) : DevicePosture
}

@OptIn(ExperimentalContracts::class)
fun isBookPosture(foldFeature: HingeInfo?): Boolean {
    contract { returns(true) implies (foldFeature != null) }
    return foldFeature?.isOccluding == true
}

@OptIn(ExperimentalContracts::class)
fun isSeparating(foldFeature: HingeInfo?): Boolean {
    contract { returns(true) implies (foldFeature != null) }
    return foldFeature?.isSeparating == true
}

/**
 * Different type of navigation supported by app depending on device size and state.
 */
enum class NavigationType {
    BOTTOM_NAVIGATION, NAVIGATION_RAIL, PERMANENT_NAVIGATION_DRAWER
}

/**
 * Different position of navigation content inside Navigation Rail, Navigation Drawer depending on device size and state.
 */
enum class NavigationContentPosition {
    TOP, CENTER
}

/**
 * App Content shown depending on device size and state.
 */
enum class ContentType {
    SINGLE_PANE, DUAL_PANE
}