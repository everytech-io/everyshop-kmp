package io.everytech.everyshop.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import io.everytech.everyshop.data.repository.ProductRepository
import io.everytech.everyshop.domain.model.Product
import io.everytech.everyshop.ui.state.UiState
import io.everytech.everyshop.util.Result
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ProductsViewModel(
    private val productRepository: ProductRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow<UiState<List<Product>>>(UiState.Loading)
    val uiState: StateFlow<UiState<List<Product>>> = _uiState.asStateFlow()
    
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()
    
    private val _selectedCategory = MutableStateFlow<String?>(null)
    val selectedCategory: StateFlow<String?> = _selectedCategory.asStateFlow()
    
    private val _categories = MutableStateFlow<List<String>>(emptyList())
    val categories: StateFlow<List<String>> = _categories.asStateFlow()
    
    private var allProducts: List<Product> = emptyList()
    
    init {
        loadProducts()
    }
    
    fun loadProducts() {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            
            when (val result = productRepository.getProducts()) {
                is Result.Success -> {
                    allProducts = result.data
                    extractCategories(allProducts)
                    filterProducts()
                }
                is Result.Error -> {
                    _uiState.value = UiState.Error(
                        message = result.message,
                        retry = ::loadProducts
                    )
                }
            }
        }
    }
    
    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
        filterProducts()
    }
    
    fun onCategorySelected(category: String?) {
        _selectedCategory.value = category
        filterProducts()
    }
    
    private fun extractCategories(products: List<Product>) {
        val categorySet = mutableSetOf<String>()
        products.forEach { product ->
            product.productType?.let { categorySet.add(it) }
        }
        _categories.value = categorySet.sorted()
    }
    
    private fun filterProducts() {
        val query = _searchQuery.value.lowercase()
        val category = _selectedCategory.value
        
        val filtered = allProducts.filter { product ->
            val matchesSearch = query.isEmpty() || 
                product.title.lowercase().contains(query) ||
                product.description?.lowercase()?.contains(query) == true
            
            val matchesCategory = category == null || product.productType == category
            
            matchesSearch && matchesCategory
        }
        
        _uiState.value = UiState.Success(filtered)
    }
}
