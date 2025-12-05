package io.everytech.everyshop.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import io.everytech.everyshop.data.repository.ProductRepository
import io.everytech.everyshop.domain.model.Collection
import io.everytech.everyshop.ui.state.UiState
import io.everytech.everyshop.util.Result
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HomeViewModel(
    private val productRepository: ProductRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow<UiState<List<Collection>>>(UiState.Loading)
    val uiState: StateFlow<UiState<List<Collection>>> = _uiState.asStateFlow()
    
    init {
        loadCollections()
    }
    
    fun loadCollections() {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            
            when (val result = productRepository.getCollections()) {
                is Result.Success -> {
                    _uiState.value = UiState.Success(result.data)
                }
                is Result.Error -> {
                    _uiState.value = UiState.Error(
                        message = result.message,
                        retry = ::loadCollections
                    )
                }
            }
        }
    }
}
