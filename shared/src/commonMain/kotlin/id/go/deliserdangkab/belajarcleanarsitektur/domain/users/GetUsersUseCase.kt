package id.go.deliserdangkab.belajarcleanarsitektur.domain.users

import id.go.deliserdangkab.belajarcleanarsitektur.domain.users.model.User

class GetUsersUseCase(
    private val repository: UsersRepository,
) {
    suspend operator fun invoke(): List<User> {
        return repository.getUsers()
    }
}