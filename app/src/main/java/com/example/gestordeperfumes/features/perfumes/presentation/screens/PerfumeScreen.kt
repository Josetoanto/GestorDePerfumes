package com.example.gestordeperfumes.features.perfumes.presentation.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.gestordeperfumes.features.perfumes.presentation.component.PerfumeItem
import com.example.gestordeperfumes.features.perfumes.presentation.viewmodels.PerfumeViewModel

@Composable
fun PerfumeScreen(
    viewModel: PerfumeViewModel
) {
    val state = viewModel.state

    LaunchedEffect(Unit) {
        viewModel.loadPerfumes()
    }

    when {
        state.isLoading -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        state.error != null -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(text = state.error!!)
            }
        }

        else -> {
            LazyColumn {
                items(state.perfumes) { perfume ->
                    PerfumeItem(perfume = perfume)
                }
            }
        }
    }
}
