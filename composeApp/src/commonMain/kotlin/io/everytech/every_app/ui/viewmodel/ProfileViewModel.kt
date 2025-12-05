package io.everytech.every_app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import io.everytech.every_app.data.models.SubscriptionTier
import io.everytech.every_app.data.models.UserProfile
import io.everytech.every_app.data.repository.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface ProfileUiState {
    data object Loading : ProfileUiState
    data class Success(val profile: UserProfile) : ProfileUiState
    data class Error(val message: String) : ProfileUiState
}

class ProfileViewModel(
    private val userRepository: UserRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow<ProfileUiState>(ProfileUiState.Loading)
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()
    
    fun loadProfile(uid: String) {
        viewModelScope.launch {
            _uiState.value = ProfileUiState.Loading
            userRepository.getUserProfile(uid)
                .onSuccess { profile ->
                    _uiState.value = ProfileUiState.Success(profile)
                }
                .onFailure { error ->
                    _uiState.value = ProfileUiState.Error(error.message ?: "Failed to load profile")
                }
        }
    }
    
    fun createProfile(uid: String, email: String) {
        viewModelScope.launch {
            val newProfile = UserProfile(
                uid = uid,
                email = email,
                createdAt = System.currentTimeMillis(),
                updatedAt = System.currentTimeMillis()
            )
            userRepository.createUserProfile(newProfile)
                .onSuccess {
                    _uiState.value = ProfileUiState.Success(newProfile)
                }
                .onFailure { error ->
                    _uiState.value = ProfileUiState.Error(error.message ?: "Failed to create profile")
                }
        }
    }
    
    fun updateDisplayName(profile: UserProfile, displayName: String) {
        viewModelScope.launch {
            val updated = profile.copy(displayName = displayName)
            userRepository.updateUserProfile(updated)
                .onSuccess {
                    _uiState.value = ProfileUiState.Success(updated)
                }
                .onFailure { error ->
                    _uiState.value = ProfileUiState.Error(error.message ?: "Failed to update name")
                }
        }
    }
    
    fun updateBio(profile: UserProfile, bio: String) {
        viewModelScope.launch {
            val updated = profile.copy(bio = bio)
            userRepository.updateUserProfile(updated)
                .onSuccess {
                    _uiState.value = ProfileUiState.Success(updated)
                }
                .onFailure { error ->
                    _uiState.value = ProfileUiState.Error(error.message ?: "Failed to update bio")
                }
        }
    }
    
    fun uploadProfilePhoto(uid: String, imageData: ByteArray) {
        viewModelScope.launch {
            val currentState = _uiState.value
            if (currentState is ProfileUiState.Success) {
                userRepository.uploadProfilePhoto(uid, imageData)
                    .onSuccess { photoUrl ->
                        val updated = currentState.profile.copy(photoUrl = photoUrl)
                        userRepository.updateUserProfile(updated)
                            .onSuccess {
                                _uiState.value = ProfileUiState.Success(updated)
                            }
                    }
                    .onFailure { error ->
                        _uiState.value = ProfileUiState.Error(error.message ?: "Failed to upload photo")
                    }
            }
        }
    }
    
    fun toggleFavoriteApp(uid: String, appId: String, isFavorite: Boolean) {
        viewModelScope.launch {
            val result = if (isFavorite) {
                userRepository.removeFavoriteApp(uid, appId)
            } else {
                userRepository.addFavoriteApp(uid, appId)
            }
            
            result.onSuccess {
                loadProfile(uid)
            }.onFailure { error ->
                _uiState.value = ProfileUiState.Error(error.message ?: "Failed to update favorites")
            }
        }
    }
    
    fun isPremiumUser(): Boolean {
        val state = _uiState.value
        if (state is ProfileUiState.Success) {
            return state.profile.subscriptionTier != SubscriptionTier.FREE
        }
        return false
    }
}
