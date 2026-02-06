package com.example.gestordeperfumes.features.perfumes.data.model

data class PerfumeDto(
    val id: Int?,
    val name: String,
    val brand: String,
    val stock: Int,
    val price: Double
)
