package com.example.gestordeperfumes.features.login.presentation.screens

import com.example.gestordeperfumes.features.login.domain.entities.User

data class LoginUiState(
    val isLoading: Boolean = false,
    val user: User? = null,
    val error: String? = null
)
