package com.example.shoplistapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.shoplistapp.domain.model.Product
import com.example.shoplistapp.domain.usecase.GetFavoritesUseCase
import com.example.shoplistapp.domain.usecase.ToggleFavoriteUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * 收藏列表 ViewModel
 */
@HiltViewModel
class FavoriteViewModel @Inject constructor(
    private val getFavoritesUseCase: GetFavoritesUseCase,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase
) : ViewModel() {

    data class UiState(
        val favorites: List<Product> = emptyList(),
        val isLoading: Boolean = false
    )

    private val _uiState = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    init {
        // 监听收藏列表变化
        viewModelScope.launch {
            getFavoritesUseCase().collect { products ->
                _uiState.update { it.copy(favorites = products, isLoading = false) }
            }
        }
    }

    /** 取消收藏 */
    fun removeFavorite(product: Product) {
        viewModelScope.launch {
            toggleFavoriteUseCase(product)
        }
    }
}
