package com.example.shoplistapp.data.remote

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * Retrofit API 接口
 * 使用 FakeStore API（https://fakestoreapi.com）作为数据源
 */
interface ProductApiService {

    /** 获取所有商品列表 */
    @GET("products")
    suspend fun getProducts(): List<ProductDto>

    /** 根据分类获取商品 */
    @GET("products/category/{category}")
    suspend fun getProductsByCategory(@Path("category") category: String): List<ProductDto>

    /** 获取单个商品详情 */
    @GET("products/{id}")
    suspend fun getProductById(@Path("id") id: Int): ProductDto

    /** 搜索商品（模糊匹配） */
    @GET("products")
    suspend fun searchProducts(@Query("q") query: String): List<ProductDto>

    /** 获取所有分类 */
    @GET("products/categories")
    suspend fun getCategories(): List<String>
}
