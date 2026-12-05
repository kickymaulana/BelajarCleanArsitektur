package id.go.deliserdangkab.belajarcleanarsitektur.data.users

import id.go.deliserdangkab.belajarcleanarsitektur.data.users.dto.UserDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

class UsersApi(
    private val client: HttpClient,
) {
    suspend fun getUsers(): List<UserDto> {
        return client
            .get("https://jsonplaceholder.typicode.com/users")
            .body()
    }
}