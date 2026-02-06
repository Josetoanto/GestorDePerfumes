package com.example.gestordeperfumes.features.login.presentation.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gestordeperfumes.features.login.domain.usecases.LoginUseCase
import com.example.gestordeperfumes.features.login.presentation.screens.LoginUiState
import kotlinx.coroutines.launch

class LoginViewModel(
    private val loginUseCase: LoginUseCase
) : ViewModel() {

    var state by mutableStateOf(LoginUiState())
        private set

    fun login(email: String, password: String) {
        state = state.copy(isLoading = true)

        viewModelScope.launch {
            try {
                val user = loginUseCase(email, password)
                state = state.copy(
                    isLoading = false,
                    user = user,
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
