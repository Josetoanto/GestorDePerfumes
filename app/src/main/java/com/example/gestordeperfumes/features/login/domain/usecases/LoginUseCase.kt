package com.example.gestordeperfumes.features.login.domain.usecases

import com.example.gestordeperfumes.features.login.domain.entities.User
import com.example.gestordeperfumes.features.login.domain.repositories.UserRepository

class LoginUseCase(
    private val repository: UserRepository
) {
    suspend operator fun invoke(email: String, password: String): User {
        return repository.login(email, password)
    }
}
