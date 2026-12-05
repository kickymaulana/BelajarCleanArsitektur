package id.go.deliserdangkab.belajarcleanarsitektur.posts

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun PostsRoute(
    viewModel: PostsViewModel,
    onBackClick: () -> Unit,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(viewModel) {
        viewModel.loadPosts()
    }

    PostsScreen(
        onBackClick = onBackClick,
        uiState = uiState,
        onRetryClick = {
            viewModel.loadPosts()
        },
    )
}
