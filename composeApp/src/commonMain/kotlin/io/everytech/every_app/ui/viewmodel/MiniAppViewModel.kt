package io.everytech.every_app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import io.everytech.every_app.data.models.App
import io.everytech.every_app.data.models.EverySpecScreen
import io.everytech.every_app.data.repository.AppRepository
import io.everytech.every_app.data.repository.AppRepositoryImpl
import io.everytech.every_app.data.repository.EverySpecRepository
import io.everytech.every_app.data.repository.EverySpecRepositoryImpl
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel for the MiniApp screen.
 *
 * Manages loading mini-app data and screen definitions.
 */
class MiniAppViewModel(
    private val appRepository: AppRepository = AppRepositoryImpl(),
    private val everySpecRepository: EverySpecRepository = EverySpecRepositoryImpl()
) : ViewModel() {
    
    private val _appState = MutableStateFlow<AppState>(AppState.Loading)
    val appState: StateFlow<AppState> = _appState.asStateFlow()
    
    private val _screenState = MutableStateFlow<ScreenState>(ScreenState.Loading)
    val screenState: StateFlow<ScreenState> = _screenState.asStateFlow()
    
    fun loadApp(appId: String) {
        viewModelScope.launch {
            _appState.value = AppState.Loading
            
            appRepository.getAppById(appId)
                .onSuccess { app ->
                    if (app != null) {
                        _appState.value = AppState.Success(app)
                    } else {
                        _appState.value = AppState.Error("App not found: $appId")
                    }
                }
                .onFailure { error ->
                    _appState.value = AppState.Error(error.message ?: "Unknown error")
                }
        }
    }
    
    fun loadScreen(appId: String, screenId: String) {
        viewModelScope.launch {
            _screenState.value = ScreenState.Loading
            
            everySpecRepository.getScreen(appId, screenId)
                .onSuccess { screen ->
                    _screenState.value = ScreenState.Success(screen)
                }
                .onFailure { error ->
                    _screenState.value = ScreenState.Error(error.message ?: "Unknown error")
                }
        }
    }
}

/**
 * UI state for the app data.
 */
sealed interface AppState {
    data object Loading : AppState
    data class Success(val app: App) : AppState
    data class Error(val message: String) : AppState
}

/**
 * UI state for the screen data.
 */
sealed interface ScreenState {
    data object Loading : ScreenState
    data class Success(val screen: EverySpecScreen) : ScreenState
    data class Error(val message: String) : ScreenState
}
