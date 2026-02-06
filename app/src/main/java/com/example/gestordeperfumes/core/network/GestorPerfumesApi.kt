package com.example.gestordeperfumes.core.network
interface GestorPerfumesApi {

    @POST("auth/login")
    suspend fun login(
        @Body request: LoginRequestDto
    ): LoginResponseDto

    @POST("auth/register")
    suspend fun register(
        @Body request: RegisterRequestDto
    ): RegisterResponseDto

    @GET("perfumes/")
    suspend fun getPerfumes(): List<PerfumeDto>

    @POST("perfumes/")
    suspend fun createPerfume(
        @Body perfume: PerfumeDto
    ): PerfumeDto
}
