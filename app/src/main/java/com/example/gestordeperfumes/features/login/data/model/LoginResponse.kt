package com.example.gestordeperfumes.features.login.data.model

data class LoginResponseDto(
    val userId: Int,
    val name: String,
    val email: String,
    val token: String
)
