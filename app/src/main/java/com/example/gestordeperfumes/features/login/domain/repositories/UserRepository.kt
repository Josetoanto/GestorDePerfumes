package com.example.gestordeperfumes.features.login.domain.repositories

import com.example.gestordeperfumes.features.login.domain.entities.User

interface UserRepository {
    suspend fun login(email: String, password: String): User
}
