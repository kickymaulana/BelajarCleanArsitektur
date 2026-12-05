package id.go.deliserdangkab.belajarcleanarsitektur.data.users.mapper

import id.go.deliserdangkab.belajarcleanarsitektur.data.users.dto.UserDto
import id.go.deliserdangkab.belajarcleanarsitektur.domain.users.model.User

fun UserDto.toDomain(): User {
    return User(
        id = id,
        name = name,
        username = username,
        email = email,
    )
}