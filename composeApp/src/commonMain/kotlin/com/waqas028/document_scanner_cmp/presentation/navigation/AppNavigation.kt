package com.waqas028.document_scanner_cmp.presentation.navigation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.PermanentNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.adaptive.WindowAdaptiveInfo
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.material3.rememberDrawerState
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.window.core.layout.WindowHeightSizeClass
import androidx.window.core.layout.WindowWidthSizeClass
import com.waqas028.document_scanner_cmp.data.model.BottomNavigationItem
import com.waqas028.document_scanner_cmp.data.utils.ContentType
import com.waqas028.document_scanner_cmp.data.utils.DevicePosture
import com.waqas028.document_scanner_cmp.data.utils.NavigationContentPosition
import com.waqas028.document_scanner_cmp.data.utils.NavigationType
import com.waqas028.document_scanner_cmp.data.utils.isBookPosture
import com.waqas028.document_scanner_cmp.data.utils.isSeparating
import com.waqas028.document_scanner_cmp.presentation.component.SimpleTopAppBar
import com.waqas028.document_scanner_cmp.presentation.home.HomeScreen
import com.waqas028.document_scanner_cmp.presentation.on_boarding.SplashScreen
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainAppNavigation(){
    val navController = rememberNavController()
    val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior(rememberTopAppBarState())
    var isShowFullScreen by rememberSaveable { mutableStateOf(false) }
    var showSimpleTopAppBar by rememberSaveable { mutableStateOf(false) }
    var bottomMenuList by remember { mutableStateOf<List<BottomNavigationItem>>(emptyList()) }
    val showFullScreenList = listOf(
        Routes.SplashScreen,
    )

    val simpleTopAppBarList = listOf(
        Routes.HomeScreen,
    )

    navController.addOnDestinationChangedListener { _, destination, _ ->
        isShowFullScreen = showFullScreenList.map { it.toString() }.any {
            destination.route?.contains(it, ignoreCase = true) == true
        }
        showSimpleTopAppBar = simpleTopAppBarList.map { it.toString() }.any {
            destination.route?.contains(it, ignoreCase = true) == true
        }
    }

    LaunchedEffect(Unit){
        bottomMenuList = getBottomMenuList()
    }

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            when {
                showSimpleTopAppBar -> {
                    SimpleTopAppBar(navController, scrollBehavior)
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    top = if (isShowFullScreen) 0.dp else innerPadding.calculateTopPadding(),
                    start = innerPadding.calculateStartPadding(LayoutDirection.Ltr),
                    end = innerPadding.calculateEndPadding(LayoutDirection.Ltr),
                )
        ) {
            AppNavigation (
                innerPadding = innerPadding,
                navController = navController,
                windowAdaptiveInfo = currentWindowAdaptiveInfo(),
                bottomMenuList = bottomMenuList,
                modifier = Modifier,
                onLogOut = {}
            )
        }
    }
}

//new
@Composable
fun AppNavigation(
    modifier: Modifier = Modifier,
    innerPadding: PaddingValues,
    navController: NavHostController,
    bottomMenuList: List<BottomNavigationItem>,
    windowAdaptiveInfo: WindowAdaptiveInfo,
    onLogOut: () -> Unit
) {
    val navigationType: NavigationType
    val contentType: ContentType
    val foldingFeature = windowAdaptiveInfo.windowPosture.hingeList.firstOrNull()
    val foldingDevicePosture = when {
        isBookPosture(foldingFeature) -> foldingFeature.bounds
        isSeparating(foldingFeature) -> windowAdaptiveInfo.windowPosture.hingeList.firstOrNull()?.isSeparating

        else -> DevicePosture.NormalPosture
    }

    when (windowAdaptiveInfo.windowSizeClass.windowWidthSizeClass) {
        WindowWidthSizeClass.COMPACT -> {
            navigationType = NavigationType.BOTTOM_NAVIGATION
            contentType = ContentType.SINGLE_PANE
        }

        WindowWidthSizeClass.MEDIUM -> {
            navigationType = NavigationType.NAVIGATION_RAIL
            contentType = if (foldingDevicePosture != DevicePosture.NormalPosture) {
                ContentType.DUAL_PANE
            } else {
                ContentType.SINGLE_PANE
            }
        }

        WindowWidthSizeClass.EXPANDED -> {
            navigationType = if (foldingDevicePosture is DevicePosture.BookPosture) {
                NavigationType.NAVIGATION_RAIL
            } else {
                NavigationType.PERMANENT_NAVIGATION_DRAWER
            }
            contentType = ContentType.DUAL_PANE
        }

        else -> {
            navigationType = NavigationType.BOTTOM_NAVIGATION
            contentType = ContentType.SINGLE_PANE
        }
    }

    val navigationContentPosition = when (windowAdaptiveInfo.windowSizeClass.windowHeightSizeClass) {
        WindowHeightSizeClass.COMPACT -> {
            NavigationContentPosition.TOP
        }

        WindowHeightSizeClass.MEDIUM,
        WindowHeightSizeClass.EXPANDED -> {
            NavigationContentPosition.CENTER
        }

        else -> {
            NavigationContentPosition.TOP
        }
    }

    NavigationWrapper(
        modifier = modifier,
        innerPadding = innerPadding,
        navController = navController,
        bottomMenuList = bottomMenuList,
        navigationType = navigationType,
        contentType = contentType,
        navigationContentPosition = navigationContentPosition,
        onLogOut = { onLogOut() }
    )
}

@Composable
fun NavigationWrapper(
    modifier: Modifier = Modifier,
    innerPadding: PaddingValues,
    navController: NavHostController,
    bottomMenuList: List<BottomNavigationItem>,
    navigationType: NavigationType,
    contentType: ContentType,
    navigationContentPosition: NavigationContentPosition,
    onLogOut: () -> Unit
) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    val navigationActions = remember(navController) {
        NavigationActions(navController)
    }
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val selectedDestination =
        navBackStackEntry?.destination?.route ?: Routes.SplashScreen::class.simpleName.orEmpty()
    val screenName = navController.currentDestination?.route?.substringAfterLast(".")

    if (navigationType == NavigationType.PERMANENT_NAVIGATION_DRAWER) {
        PermanentNavigationDrawer(drawerContent = {
            if (bottomMenuList.any { screenName == it.route.toString() }) PermanentNavigationDrawerContent(
                bottomMenuList = bottomMenuList,
                selectedDestination = selectedDestination,
                navigationContentPosition = navigationContentPosition,
                navigateToTopLevelDestination = navigationActions::navigateTo,
                onLogOut = { onLogOut() }
            )
        }) {
            AppContent(
                modifier = modifier,
                innerPadding = innerPadding,
                bottomMenuList = bottomMenuList,
                navigationType = navigationType,
                contentType = contentType,
                navigationContentPosition = navigationContentPosition,
                navController = navController,
                selectedDestination = selectedDestination,
                navigateToTopLevelDestination = navigationActions::navigateTo,
                onLogOut = { onLogOut() }
            )
        }
    } else {
        ModalNavigationDrawer(
            drawerContent = {
                if (bottomMenuList.any { screenName == it.route.toString() } && 1 == 2) ModalNavigationDrawerContent(
                    bottomMenuList = bottomMenuList,
                    selectedDestination = selectedDestination,
                    navigationContentPosition = navigationContentPosition,
                    navigateToTopLevelDestination = navigationActions::navigateTo,
                    onDrawerClicked = {
                        scope.launch {
                            drawerState.close()
                        }
                    },
                    onLogOut = { onLogOut() }
                )
            },
            drawerState = drawerState,
        ) {
            AppContent(
                modifier = modifier,
                innerPadding = innerPadding,
                bottomMenuList = bottomMenuList,
                navigationType = navigationType,
                contentType = contentType,
                navigationContentPosition = navigationContentPosition,
                navController = navController,
                selectedDestination = selectedDestination,
                navigateToTopLevelDestination = navigationActions::navigateTo
            ) {
                scope.launch {
                    drawerState.open()
                }
            }
        }
    }
}

@Composable
fun AppContent(
    modifier: Modifier = Modifier,
    innerPadding: PaddingValues,
    bottomMenuList: List<BottomNavigationItem>,
    navigationType: NavigationType,
    contentType: ContentType,
    navigationContentPosition: NavigationContentPosition,
    navController: NavHostController,
    selectedDestination: String,
    navigateToTopLevelDestination: (BottomNavigationItem) -> Unit,
    onDrawerClicked: () -> Unit = {},
    onLogOut: () -> Unit
) {
    val screenName = navController.currentDestination?.route?.substringAfterLast(".")

    Row(modifier = modifier.fillMaxSize()) {
        if (bottomMenuList.any { screenName == it.route.toString() }) AnimatedVisibility(
            visible = navigationType == NavigationType.NAVIGATION_RAIL
        ) {
            NavigationRail(
                bottomMenuList = bottomMenuList,
                selectedDestination = selectedDestination,
                navigationContentPosition = navigationContentPosition,
                navigateToTopLevelDestination = navigateToTopLevelDestination,
                onDrawerClicked = onDrawerClicked,
                onLogOut = { onLogOut() }
            )
        }
        Column(modifier = Modifier.fillMaxSize()) {
            AppNavHost(
                innerPadding = innerPadding,
                navController = navController,
                contentType = contentType,
                navigationType = navigationType,
                modifier = Modifier.weight(1f),
            )
            if (bottomMenuList.map { it.route.toString() }.any { it.contains(screenName.orEmpty(), ignoreCase = true) })
                AnimatedVisibility(visible = navigationType == NavigationType.BOTTOM_NAVIGATION) {
                    BottomNavigationBar(
                        bottomMenuList = bottomMenuList,
                        selectedDestination = selectedDestination,
                        navigateToTopLevelDestination = navigateToTopLevelDestination
                    )
                }
        }
    }
}

@Composable
fun AppNavHost(
    innerPadding: PaddingValues,
    navController: NavHostController,
    contentType: ContentType,
    navigationType: NavigationType,
    modifier: Modifier = Modifier
) {
    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = Routes.SplashScreen
    ) {
        composable<Routes.SplashScreen>(
            enterTransition = { EnterTransition.None },
            exitTransition = { ExitTransition.None }
        ) {
            SplashScreen(navController)
        }

        composable<Routes.HomeScreen>(
            enterTransition = { EnterTransition.None },
            exitTransition = { ExitTransition.None }
        ) {
            HomeScreen()
        }
    }
}