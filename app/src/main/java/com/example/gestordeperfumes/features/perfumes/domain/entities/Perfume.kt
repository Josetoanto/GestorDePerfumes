package com.example.gestordeperfumes.features.perfumes.domain.entities

data class Perfume(
    val id: Int?,
    val name: String,
    val brand: String,
    val stock: Int,
    val price: Double
)
