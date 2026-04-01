package com.example.shoplistapp.ui.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.shoplistapp.domain.model.Product
import com.example.shoplistapp.domain.usecase.CheckFavoriteUseCase
import com.example.shoplistapp.domain.usecase.GetProductDetailUseCase
import com.example.shoplistapp.domain.usecase.ToggleFavoriteUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * 商品详情 ViewModel
 * 通过 SavedStateHandle 获取导航参数中的商品 ID
 */
@HiltViewModel
class ProductDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val getProductDetailUseCase: GetProductDetailUseCase,
    private val checkFavoriteUseCase: CheckFavoriteUseCase,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase
) : ViewModel() {

    data class UiState(
        val product: Product? = null,
        val isFavorite: Boolean = false,
        val isLoading: Boolean = false,
        val error: String? = null
    )

    private val _uiState = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    private val productId: Int = savedStateHandle["productId"] ?: -1

    init {
        loadProductDetail()
    }

    private fun loadProductDetail() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            try {
                val product = getProductDetailUseCase(productId)
                _uiState.update { it.copy(product = product, isLoading = false) }

                // 监听收藏状态变化
                checkFavoriteUseCase(productId)
                    .collect { isFav ->
                        _uiState.update { it.copy(isFavorite = isFav) }
                    }
            } catch (e: Exception) {
                _uiState.update { it.copy(isLoading = false, error = e.message) }
            }
        }
    }

    /** 切换收藏 */
    fun toggleFavorite() {
        val product = _uiState.value.product ?: return
        viewModelScope.launch {
            toggleFavoriteUseCase(product)
        }
    }
}
