package com.example.shoplistapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Room 实体 —— 收藏商品表
 * 对应本地数据库中的 "favorites" 表
 */
@Entity(tableName = "favorites")
data class FavoriteProduct(
    @PrimaryKey
    val id: Int,              // 商品 ID（主键）
    val title: String,         // 商品名称
    val price: Double,         // 商品价格
    val description: String,   // 商品描述
    val image: String,         // 商品图片 URL
    val category: String,      // 商品分类
    val rating: Double         // 商品评分
)
