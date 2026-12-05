package id.go.deliserdangkab.belajarcleanarsitektur.data.users

import id.go.deliserdangkab.belajarcleanarsitektur.data.users.mapper.toDomain
import id.go.deliserdangkab.belajarcleanarsitektur.domain.users.UsersRepository
import id.go.deliserdangkab.belajarcleanarsitektur.domain.users.model.User

class UsersRepositoryImpl(
    private val api: UsersApi,
) : UsersRepository {
    override suspend fun getUsers(): List<User> {
        return api.getUsers().map { it.toDomain() }
    }
}