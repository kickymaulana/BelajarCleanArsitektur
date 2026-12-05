package id.go.deliserdangkab.belajarcleanarsitektur.data.posts

import id.go.deliserdangkab.belajarcleanarsitektur.data.posts.mapper.toDomain
import id.go.deliserdangkab.belajarcleanarsitektur.domain.posts.PostsRepository
import id.go.deliserdangkab.belajarcleanarsitektur.domain.posts.model.Post

class PostsRepositoryImpl(
    private val api: PostsApi,
) : PostsRepository {
    override suspend fun getPosts(): List<Post> {
        return api.getPosts().map { it.toDomain() }
    }

}