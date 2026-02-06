package com.example.gestordeperfumes.features.login.di

import com.example.gestordeperfumes.core.network.GestorPerfumesApi
import com.example.gestordeperfumes.features.login.data.datasource.LoginRemoteDataSource
import com.example.gestordeperfumes.features.login.data.repository.UserRepositoryImpl
import com.example.gestordeperfumes.features.login.domain.usecases.LoginUseCase
import com.example.gestordeperfumes.features.login.presentation.viewmodels.LoginViewModelFactory

class LoginModule(
    private val api: GestorPerfumesApi
) {

    private val remoteDataSource by lazy { LoginRemoteDataSource(api) }
    private val repository by lazy { UserRepositoryImpl(remoteDataSource) }
    private val loginUseCase by lazy { LoginUseCase(repository) }

    fun provideViewModelFactory(): LoginViewModelFactory {
        return LoginViewModelFactory(loginUseCase)
    }
}
