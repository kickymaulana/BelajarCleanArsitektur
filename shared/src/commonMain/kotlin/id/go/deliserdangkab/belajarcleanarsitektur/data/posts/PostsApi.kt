package id.go.deliserdangkab.belajarcleanarsitektur.data.posts

import id.go.deliserdangkab.belajarcleanarsitektur.data.posts.dto.PostDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

class PostsApi(
    private val client: HttpClient,
) {
    suspend fun getPosts(): List<PostDto> {
        return client
            .get("https://jsonplaceholder.typicode.com/posts")
            .body()
    }
}