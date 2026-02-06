package com.example.gestordeperfumes.features.login.data.mapper

import com.example.gestordeperfumes.features.login.data.model.LoginResponseDto
import com.example.gestordeperfumes.features.login.domain.entities.User

object UserMapper {
    fun fromDto(dto: LoginResponseDto): User {
        return User(
            id = dto.userId,
            name = dto.name,
            email = dto.email,
            token = dto.token
        )
    }
}
