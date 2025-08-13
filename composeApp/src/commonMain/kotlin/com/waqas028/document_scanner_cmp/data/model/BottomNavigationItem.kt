package com.waqas028.document_scanner_cmp.data.model

import org.jetbrains.compose.resources.DrawableResource

data class BottomNavigationItem(
    val title: String,
    val route: Any,
    val selectedIcon: DrawableResource,
    val unSelectedIcon: DrawableResource
)