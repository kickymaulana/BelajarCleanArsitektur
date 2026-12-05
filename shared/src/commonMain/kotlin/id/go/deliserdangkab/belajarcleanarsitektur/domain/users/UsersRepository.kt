package id.go.deliserdangkab.belajarcleanarsitektur.domain.users

import id.go.deliserdangkab.belajarcleanarsitektur.domain.users.model.User

interface UsersRepository {
    suspend fun getUsers(): List<User>
}
