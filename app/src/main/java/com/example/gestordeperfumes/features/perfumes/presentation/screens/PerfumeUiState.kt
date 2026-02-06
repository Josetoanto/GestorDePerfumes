package com.example.gestordeperfumes.features.perfumes.presentation.screens

import com.example.gestordeperfumes.features.perfumes.domain.entities.Perfume

data class PerfumeUiState(
    val isLoading: Boolean = false,
    val perfumes: List<Perfume> = emptyList(),
    val error: String? = null
)
