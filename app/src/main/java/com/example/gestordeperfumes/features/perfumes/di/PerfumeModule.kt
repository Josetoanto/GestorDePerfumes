package com.example.gestordeperfumes.features.perfumes.di

import com.example.gestordeperfumes.core.network.GestorPerfumesApi
import com.example.gestordeperfumes.features.perfumes.data.datasource.PerfumeRemoteDataSource
import com.example.gestordeperfumes.features.perfumes.data.repository.PerfumeRepositoryImpl
import com.example.gestordeperfumes.features.perfumes.domain.usecases.GetPerfumesUseCase
import com.example.gestordeperfumes.features.perfumes.presentation.viewmodels.PerfumeViewModel
import kotlin.getValue

class PerfumeModule(
    private val api: GestorPerfumesApi
) {

    private val remoteDataSource by lazy {
        PerfumeRemoteDataSource(api)
    }

    private val repository by lazy {
        PerfumeRepositoryImpl(remoteDataSource)
    }

    fun provideViewModel(): PerfumeViewModel {
        return PerfumeViewModel(
            getPerfumesUseCase = GetPerfumesUseCase(repository)
        )
    }
}
