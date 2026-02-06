package com.example.gestordeperfumes.features.login.data.repository

import com.example.gestordeperfumes.features.login.data.datasource.LoginRemoteDataSource
import com.example.gestordeperfumes.features.login.data.mapper.UserMapper
import com.example.gestordeperfumes.features.login.domain.entities.User
import com.example.gestordeperfumes.features.login.domain.repositories.UserRepository

class UserRepositoryImpl(
    private val remoteDataSource: LoginRemoteDataSource
) : UserRepository {

    override suspend fun login(email: String, password: String): User {
        val response = remoteDataSource.login(email, password)
        return UserMapper.fromDto(response)
    }
}
