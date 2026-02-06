package com.example.gestordeperfumes.features.perfumes.data.repository

import com.example.gestordeperfumes.features.perfumes.data.datasource.PerfumeRemoteDataSource
import com.example.gestordeperfumes.features.perfumes.data.mapper.PerfumeMapper
import com.example.gestordeperfumes.features.perfumes.domain.entities.Perfume
import com.example.gestordeperfumes.features.perfumes.domain.repositories.PerfumeRepository

class PerfumeRepositoryImpl(
    private val remoteDataSource: PerfumeRemoteDataSource
) : PerfumeRepository {

    override suspend fun getPerfumes(): List<Perfume> {
        return remoteDataSource
            .getPerfumes()
            .map { PerfumeMapper.toEntity(it) }
    }
}
