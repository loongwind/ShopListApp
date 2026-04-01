package com.example.shoplistapp.data.repository

import com.example.shoplistapp.data.local.FavoriteProduct
import com.example.shoplistapp.data.local.FavoriteProductDao
import com.example.shoplistapp.data.remote.ProductApiService
import com.example.shoplistapp.domain.model.Product
import com.example.shoplistapp.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

/**
 * 商品仓库实现类
 * 整合远程数据（Retrofit）和本地数据（Room），实现离线收藏功能
 */
class ProductRepositoryImpl @Inject constructor(
    private val apiService: ProductApiService,
    private val favoriteDao: FavoriteProductDao
) : ProductRepository {

    /** 获取所有商品（从网络） */
    override suspend fun getProducts(): List<Product> {
        return apiService.getProducts().map { it.toDomain() }
    }

    /** 获取商品详情 */
    override suspend fun getProductById(id: Int): Product {
        return apiService.getProductById(id).toDomain()
    }

    /** 获取所有分类 */
    override suspend fun getCategories(): List<String> {
        return apiService.getCategories()
    }

    /** 按分类获取商品 */
    override suspend fun getProductsByCategory(category: String): List<Product> {
        return apiService.getProductsByCategory(category).map { it.toDomain() }
    }

    /** 获取收藏列表（从本地数据库，Flow 响应式） */
    override fun getFavorites(): Flow<List<Product>> {
        return favoriteDao.getAllFavorites().map { list ->
            list.map { it.toDomain() }
        }
    }

    /** 检查是否已收藏 */
    override fun isFavorite(productId: Int): Flow<Boolean> {
        return favoriteDao.isFavorite(productId)
    }

    /** 切换收藏状态 */
    override suspend fun toggleFavorite(product: Product) {
        val isFav = favoriteDao.isFavorite(product.id)
        // Flow.first() 获取当前值（需要 import kotlinx.coroutines.flow.first）
        val current = kotlinx.coroutines.flow.first(isFav)
        if (current) {
            favoriteDao.removeFavoriteById(product.id)
        } else {
            favoriteDao.addFavorite(product.toLocal())
        }
    }

    /** 搜索商品（从网络获取后在本地过滤标题） */
    override suspend fun searchProducts(query: String): List<Product> {
        val all = apiService.getProducts().map { it.toDomain() }
        return if (query.isBlank()) all
        else all.filter { it.title.contains(query, ignoreCase = true) }
    }
}

// ========== DTO / Entity ↔ Domain Model 的映射扩展函数 ==========

/** DTO → 领域模型 */
fun com.example.shoplistapp.data.remote.ProductDto.toDomain(): Product {
    return Product(
        id = id,
        title = title,
        price = price,
        description = description,
        category = category,
        image = image,
        rating = rating.rate,
        ratingCount = rating.count
    )
}

/** 领域模型 → 本地实体 */
fun Product.toLocal(): FavoriteProduct {
    return FavoriteProduct(
        id = id,
        title = title,
        price = price,
        description = description,
        image = image,
        category = category,
        rating = rating
    )
}

/** 本地实体 → 领域模型 */
fun FavoriteProduct.toDomain(): Product {
    return Product(
        id = id,
        title = title,
        price = price,
        description = description,
        category = category,
        image = image,
        rating = rating,
        ratingCount = 0,
        isFavorite = true
    )
}
