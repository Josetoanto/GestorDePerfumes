package com.example.gestordeperfumes.features.perfumes.data.datasource

import com.example.gestordeperfumes.core.network.GestorPerfumesApi
import com.example.gestordeperfumes.features.perfumes.data.model.PerfumeDto

class PerfumeRemoteDataSource(
    private val api: GestorPerfumesApi
) {

    suspend fun getPerfumes(): List<PerfumeDto> {
        return api.getPerfumes()
    }
}
