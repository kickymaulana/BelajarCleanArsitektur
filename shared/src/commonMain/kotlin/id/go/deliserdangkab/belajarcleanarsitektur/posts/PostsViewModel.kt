package id.go.deliserdangkab.belajarcleanarsitektur.posts

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.go.deliserdangkab.belajarcleanarsitektur.domain.posts.GetPostsUseCase
import id.go.deliserdangkab.belajarcleanarsitektur.domain.posts.model.Post
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.CancellationException

data class PostsUiState(
    val isLoading: Boolean = false,
    val posts: List<Post> = emptyList(),
    val error: String? = null,
)

class PostsViewModel(
    private val getPosts: GetPostsUseCase,
) : ViewModel() {
    private val _uiState = MutableStateFlow(PostsUiState())
    val uiState: StateFlow<PostsUiState> = _uiState.asStateFlow()

    fun loadPosts() {
        if (_uiState.value.isLoading) return
        viewModelScope.launch {
            _uiState.value = PostsUiState(isLoading = true)

            try {
                val posts = getPosts()
                _uiState.value = PostsUiState(posts = posts)
            } catch (exception: CancellationException) {
                throw exception
            } catch (exception: Exception) {
                _uiState.value = PostsUiState(
                    error = exception.message ?: "Gagal memuat posts"
                )
            }
        }
    }
}
