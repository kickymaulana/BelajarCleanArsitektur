package id.go.deliserdangkab.belajarcleanarsitektur.data.posts.mapper

import id.go.deliserdangkab.belajarcleanarsitektur.data.posts.dto.PostDto
import id.go.deliserdangkab.belajarcleanarsitektur.domain.posts.model.Post

fun PostDto.toDomain(): Post {
    return Post(
        id = id,
        userId = userId,
        title = title,
        body = body,
    )
}