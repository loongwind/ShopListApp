package com.example.shoplistapp.domain.model

/**
 * 商品领域模型 —— 业务层统一使用的数据结构
 * 与 DTO 解耦，可自由增减业务字段
 */
data class Product(
    val id: Int,
    val title: String,
    val price: Double,
    val description: String,
    val category: String,
    val image: String,
    val rating: Double,       // 平均评分
    val ratingCount: Int,     // 评价数量
    val isFavorite: Boolean = false  // 是否已收藏
)
