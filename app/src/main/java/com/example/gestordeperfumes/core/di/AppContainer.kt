package com.example.gestordeperfumes.core.di

class AppContainer {

    private var token: String? = null

    fun setToken(newToken: String) {
        token = newToken
    }

    private val api: GestorPerfumesApi by lazy {
        RetrofitClient.create { token }
    }

    val perfumeModule by lazy {
        PerfumeModule(api)
    }

    val loginModule by lazy {
        LoginModule(api, this)
    }

    val registerModule by lazy {
        RegisterModule(api)
    }
}
