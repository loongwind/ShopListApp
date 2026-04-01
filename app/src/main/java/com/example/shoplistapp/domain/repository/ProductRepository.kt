package com.example.shoplistapp.domain.repository

import com.example.shoplistapp.domain.model.Product
import kotlinx.coroutines.flow.Flow

/**
 * 商品仓库接口 —— 定义数据操作的契约
 * Repository 模式将数据源细节与 UI 层解耦
 */
interface ProductRepository {

    /** 获取所有商品 */
    suspend fun getProducts(): List<Product>

    /** 获取商品详情 */
    suspend fun getProductById(id: Int): Product

    /** 获取所有分类 */
    suspend fun getCategories(): List<String>

    /** 按分类筛选 */
    suspend fun getProductsByCategory(category: String): List<Product>

    /** 获取所有收藏商品（Flow 响应式） */
    fun getFavorites(): Flow<List<Product>>

    /** 检查是否已收藏 */
    fun isFavorite(productId: Int): Flow<Boolean>

    /** 切换收藏状态 */
    suspend fun toggleFavorite(product: Product)

    /** 搜索商品（本地过滤） */
    suspend fun searchProducts(query: String): List<Product>
}
