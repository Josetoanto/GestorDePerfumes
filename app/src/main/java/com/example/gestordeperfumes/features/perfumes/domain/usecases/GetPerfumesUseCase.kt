package com.example.gestordeperfumes.features.perfumes.domain.usecases

import com.example.gestordeperfumes.features.perfumes.domain.entities.Perfume
import com.example.gestordeperfumes.features.perfumes.domain.repositories.PerfumeRepository

class GetPerfumesUseCase(
    private val repository: PerfumeRepository
) {
    suspend operator fun invoke(): List<Perfume> {
        return repository.getPerfumes()
    }
}
