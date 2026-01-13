package com.sheylasoftware.testapp.data.mapper

import com.sheylasoftware.testapp.data.model.UserDto
import com.sheylasoftware.testapp.domain.model.User

fun UserDto.toDomain(): User? {
    /*
     Reglas:
     - Si id, fullName o age son null → devolver null
     - Mapear fullName → name
     - NO lanzar excepciones
     */
    return null
}