package com.example.gestordeperfumes.core.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import com.example.gestordeperfumes.core.di.AppContainer

@Composable
fun FeatureNavGraph(
    navController: NavHostController,
    appContainer: AppContainer
) {
    androidx.navigation.NavHost(
        navController = navController,
        startDestination = Screens.Login.route
    ) {

        loginNavGraph(
            navController,
            appContainer.loginModule
        )

        registerNavGraph(
            navController,
            appContainer.registerModule
        )

        perfumeNavGraph(
            appContainer.perfumeModule.provideViewModel()
        )
    }
}
