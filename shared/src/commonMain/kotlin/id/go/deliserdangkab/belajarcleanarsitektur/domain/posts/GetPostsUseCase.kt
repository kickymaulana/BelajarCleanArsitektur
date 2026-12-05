package id.go.deliserdangkab.belajarcleanarsitektur.domain.posts

import id.go.deliserdangkab.belajarcleanarsitektur.domain.posts.model.Post


class GetPostsUseCase(
    private val repository: PostsRepository,
) {
    suspend operator fun invoke(): List<Post> {
        return repository.getPosts()
    }
}