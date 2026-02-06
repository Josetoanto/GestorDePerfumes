package com.example.gestordeperfumes.features.login.data.datasource

import com.example.gestordeperfumes.core.network.GestorPerfumesApi
import com.example.gestordeperfumes.features.login.data.model.LoginRequestDto
import com.example.gestordeperfumes.features.login.data.model.LoginResponseDto

class LoginRemoteDataSource(
    private val api: GestorPerfumesApi
) {
    suspend fun login(email: String, password: String): LoginResponseDto {
        return api.login(LoginRequestDto(email, password))
    }
}
