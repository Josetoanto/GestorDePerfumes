package com.example.gestordeperfumes.features.perfumes.domain.repositories

import com.example.gestordeperfumes.features.perfumes.domain.entities.Perfume

interface PerfumeRepository {
    suspend fun getPerfumes(): List<Perfume>
}
