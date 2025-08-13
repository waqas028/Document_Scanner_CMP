package com.waqas028.document_scanner_cmp.presentation.navigation

import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import com.waqas028.document_scanner_cmp.data.model.BottomNavigationItem
import kotlinx.serialization.Serializable

object Routes {
    @Serializable
    data object SplashScreen {
        override fun toString() = "SplashScreen"
    }

    @Serializable
    data object HomeScreen {
        override fun toString() = "HomeScreen"
    }
}

class NavigationActions(private val navController: NavHostController) {

    fun navigateTo(destination: BottomNavigationItem) {
        navController.navigate(destination.route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }
}

suspend fun getBottomMenuList() = emptyList<BottomNavigationItem>()