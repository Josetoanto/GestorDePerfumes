package com.example.gestordeperfumes.features.perfumes.presentation.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gestordeperfumes.features.perfumes.domain.usecases.GetPerfumesUseCase
import com.example.gestordeperfumes.features.perfumes.presentation.screens.PerfumeUiState
import kotlinx.coroutines.launch

class PerfumeViewModel(
    private val getPerfumesUseCase: GetPerfumesUseCase
) : ViewModel() {

    var state by mutableStateOf(PerfumeUiState())
        private set

    fun loadPerfumes() {
        state = state.copy(isLoading = true)

        viewModelScope.launch {
            try {
                val perfumes = getPerfumesUseCase()
                state = state.copy(
                    isLoading = false,
                    perfumes = perfumes,
                    error = null
                )
            } catch (e: Exception) {
                state = state.copy(
                    isLoading = false,
                    error = e.message ?: "Error desconocido"
                )
            }
        }
    }
}
