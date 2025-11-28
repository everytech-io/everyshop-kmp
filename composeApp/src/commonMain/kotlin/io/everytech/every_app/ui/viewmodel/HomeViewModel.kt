package io.everytech.every_app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import io.everytech.every_app.data.models.App
import io.everytech.every_app.data.repository.AppRepository
import io.everytech.every_app.data.repository.AppRepositoryImpl
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel for the Home screen.
 *
 * Manages the list of available mini-apps.
 */
class HomeViewModel(
    private val appRepository: AppRepository = AppRepositoryImpl()
) : ViewModel() {
    
    private val _uiState = MutableStateFlow<HomeUiState>(HomeUiState.Loading)
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()
    
    init {
        loadApps()
    }
    
    fun loadApps() {
        viewModelScope.launch {
            _uiState.value = HomeUiState.Loading
            
            appRepository.getApps()
                .onSuccess { apps ->
                    _uiState.value = HomeUiState.Success(apps)
                }
                .onFailure { error ->
                    _uiState.value = HomeUiState.Error(error.message ?: "Unknown error")
                }
        }
    }
}

/**
 * UI state for the Home screen.
 */
sealed interface HomeUiState {
    data object Loading : HomeUiState
    data class Success(val apps: List<App>) : HomeUiState
    data class Error(val message: String) : HomeUiState
}
