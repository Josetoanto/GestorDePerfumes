package com.example.gestordeperfumes.features.perfumes.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.gestordeperfumes.features.perfumes.presentation.screens.PerfumeScreen
import com.example.gestordeperfumes.features.perfumes.presentation.viewmodels.PerfumeViewModel

fun NavGraphBuilder.perfumeNavGraph(
    viewModel: PerfumeViewModel
) {
    composable("perfumes") {
        PerfumeScreen(viewModel)
    }
}
