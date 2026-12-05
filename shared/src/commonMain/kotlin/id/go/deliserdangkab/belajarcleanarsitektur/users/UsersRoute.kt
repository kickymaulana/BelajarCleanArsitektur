package id.go.deliserdangkab.belajarcleanarsitektur.users

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun UsersRoute(
    viewModel: UsersViewModel,
    onBackClick: () -> Unit,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(viewModel) {
        viewModel.loadUsers()
    }

    UsersScreen(
        onBackClick = onBackClick,
        uiState = uiState,
        onRetryClick = {
            viewModel.loadUsers()
        },
    )
}