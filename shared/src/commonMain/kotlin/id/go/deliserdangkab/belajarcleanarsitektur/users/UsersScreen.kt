package id.go.deliserdangkab.belajarcleanarsitektur.users

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun UsersScreen(
    onBackClick: () -> Unit,
    uiState: UsersUiState = UsersUiState(),
    onRetryClick: () -> Unit = {},
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Button(onClick = onBackClick) {
            Text(text = "Kembali")
        }

        Text(
            text = "Daftar Users",
            style = MaterialTheme.typography.headlineMedium,
        )
        when {
            uiState.isLoading -> {
                CircularProgressIndicator()
            }
            uiState.error != null -> {
                Text(text = uiState.error)
                Button(onClick = onRetryClick) {
                    Text(text = "Coba Lagi")
                }
            }

            uiState.users.isEmpty() -> {
                Text(text = "Belum ada Users")
            }
            else -> {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    items(
                        items = uiState.users,
                        key = { user -> user.id },
                    ) { user ->
                        Column(
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Text(
                                text = user.name,
                                style = MaterialTheme.typography.titleMedium,
                            )

                            Text(text = user.email)
                            HorizontalDivider()
                        }
                    }
                }
            }
        }
    }
}
