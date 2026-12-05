package id.go.deliserdangkab.belajarcleanarsitektur.users

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.go.deliserdangkab.belajarcleanarsitektur.domain.users.GetUsersUseCase
import id.go.deliserdangkab.belajarcleanarsitektur.domain.users.model.User
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.CancellationException
data class UsersUiState(
    val isLoading: Boolean = false,
    val users: List<User> = emptyList(),
    val error: String? = null,
)

class UsersViewModel(
    private val getUsers: GetUsersUseCase,
) : ViewModel() {
    private val _uiState = MutableStateFlow(UsersUiState())
    val uiState: StateFlow<UsersUiState> = _uiState.asStateFlow()

    fun loadUsers() {
        if (_uiState.value.isLoading) return
        viewModelScope.launch {
            _uiState.value = UsersUiState(isLoading = true)

            try {
                val users = getUsers()
                _uiState.value = UsersUiState(users = users)
            } catch (exception: CancellationException) {
                throw exception
            } catch (exception: Exception) {
                _uiState.value = UsersUiState(
                    error = exception.message ?: "Gagal memuat users"
                )
            }
        }
    }
}