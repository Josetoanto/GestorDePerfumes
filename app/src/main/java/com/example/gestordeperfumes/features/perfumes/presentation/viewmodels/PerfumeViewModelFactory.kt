package com.example.gestordeperfumes.features.perfumes.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.gestordeperfumes.features.perfumes.domain.usecases.GetPerfumesUseCase

class PerfumeViewModelFactory(
    private val getPerfumesUseCase: GetPerfumesUseCase
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(PerfumeViewModel::class.java)) {
            return PerfumeViewModel(getPerfumesUseCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
