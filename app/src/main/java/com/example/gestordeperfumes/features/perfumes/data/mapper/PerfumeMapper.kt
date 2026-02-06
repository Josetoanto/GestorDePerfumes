package com.example.gestordeperfumes.features.perfumes.data.mapper

import com.example.gestordeperfumes.features.perfumes.data.model.PerfumeDto
import com.example.gestordeperfumes.features.perfumes.domain.entities.Perfume

object PerfumeMapper {
    fun toEntity(dto: PerfumeDto): Perfume {
        return Perfume(
            id = dto.id,
            name = dto.name,
            brand = dto.brand,
            stock = dto.stock,
            price = dto.price
        )
    }
}

