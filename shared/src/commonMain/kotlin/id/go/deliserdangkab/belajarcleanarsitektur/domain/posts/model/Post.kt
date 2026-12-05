package id.go.deliserdangkab.belajarcleanarsitektur.domain.posts.model

data class Post(
    val id: Int,
    val userId: Int,
    val title: String,
    val body: String,
)
