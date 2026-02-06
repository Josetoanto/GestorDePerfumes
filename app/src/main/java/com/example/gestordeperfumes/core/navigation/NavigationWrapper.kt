package com.example.gestordeperfumes.core.navigation

import androidx.compose.runtime.Composable

@Composable
fun NavigationWrapper(appContainer: AppContainer) {

    val navController = rememberNavController()

    FeatureNavGraph(
        navController = navController,
        appContainer = appContainer
    )
}
