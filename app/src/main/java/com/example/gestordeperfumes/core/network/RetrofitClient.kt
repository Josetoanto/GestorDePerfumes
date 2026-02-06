package com.example.gestordeperfumes.core.network

object RetrofitClient {

    fun create(tokenProvider: () -> String?): GestorPerfumesApi {

        val client = OkHttpClient.Builder()
            .addInterceptor(AuthInterceptor(tokenProvider))
            .addInterceptor(HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BODY
            })
            .build()

        return Retrofit.Builder()
            .baseUrl("http://10.0.2.2:8000/")
            .addConverterFactory(GsonConverterFactory.create())
            .client(client)
            .build()
            .create(GestorPerfumesApi::class.java)
    }
}
