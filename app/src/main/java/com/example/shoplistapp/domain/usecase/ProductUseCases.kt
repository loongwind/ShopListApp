package com.example.shoplistapp.domain.usecase

import com.example.shoplistapp.domain.model.Product
import com.example.shoplistapp.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * 获取商品列表用例 (UseCase)
 * Clean Architecture 中的「用例层」封装单一业务操作
 */
class GetProductsUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    suspend operator fun invoke(): List<Product> = repository.getProducts()
}

/** 获取商品详情 */
class GetProductDetailUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    suspend operator fun invoke(id: Int): Product = repository.getProductById(id)
}

/** 获取分类列表 */
class GetCategoriesUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    suspend operator fun invoke(): List<String> = repository.getCategories()
}

/** 按分类筛选 */
class GetProductsByCategoryUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    suspend operator fun invoke(category: String): List<Product> =
        repository.getProductsByCategory(category)
}

/** 获取收藏列表 */
class GetFavoritesUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    operator fun invoke(): Flow<List<Product>> = repository.getFavorites()
}

/** 检查是否已收藏 */
class CheckFavoriteUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    operator fun invoke(productId: Int): Flow<Boolean> = repository.isFavorite(productId)
}

/** 切换收藏状态 */
class ToggleFavoriteUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    suspend operator fun invoke(product: Product) = repository.toggleFavorite(product)
}

/** 搜索商品 */
class SearchProductsUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    suspend operator fun invoke(query: String): List<Product> =
        repository.searchProducts(query)
}
