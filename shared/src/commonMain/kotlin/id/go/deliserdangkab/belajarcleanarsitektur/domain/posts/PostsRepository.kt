package id.go.deliserdangkab.belajarcleanarsitektur.domain.posts

import id.go.deliserdangkab.belajarcleanarsitektur.domain.posts.model.Post

interface PostsRepository {
    suspend fun getPosts(): List<Post>
}
