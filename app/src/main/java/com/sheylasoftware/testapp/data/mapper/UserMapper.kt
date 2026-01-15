package com.sheylasoftware.testapp.data.mapper

import com.sheylasoftware.testapp.data.model.UserDto
import com.sheylasoftware.testapp.domain.model.User

fun UserDto.toDomain(): User? {
    // Validar campos obligatorios
    if (id == null || fullName == null || age == null) {
        return null
    }

    // Mapear a modelo de dominio
    return User(
        id = id,
        name = fullName,
        age = age
    )
}
