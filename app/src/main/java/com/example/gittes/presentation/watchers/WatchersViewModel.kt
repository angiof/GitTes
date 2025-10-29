package com.example.gittes.presentation.watchers

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gittes.data.model.User
import com.example.gittes.data.repository.GitHubRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class WatchersUiState(
    val watchers: List<User> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

class WatchersViewModel(
    private val repository: GitHubRepository = GitHubRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(WatchersUiState())
    val uiState: StateFlow<WatchersUiState> = _uiState.asStateFlow()

    fun loadWatchers(owner: String, repo: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)

            repository.getWatchers(owner, repo)
                .onSuccess { users ->
                    _uiState.value = _uiState.value.copy(
                        watchers = users,
                        isLoading = false
                    )
                }
                .onFailure { throwable ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = throwable.message ?: "An error occurred"
                    )
                }
        }
    }
}
