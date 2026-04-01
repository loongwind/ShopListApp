package com.example.shoplistapp.data.remote

import com.google.gson.annotations.SerializedName

/**
 * 商品网络数据传输对象 (DTO)
 * 字段名与 FakeStore API 返回的 JSON 对应
 */
data class ProductDto(
    @SerializedName("id")
    val id: Int,
    @SerializedName("title")
    val title: String,
    @SerializedName("price")
    val price: Double,
    @SerializedName("description")
    val description: String,
    @SerializedName("category")
    val category: String,
    @SerializedName("image")
    val image: String,
    @SerializedName("rating")
    val rating: RatingDto
)

/**
 * 评分 DTO（嵌套对象）
 */
data class RatingDto(
    @SerializedName("rate")
    val rate: Double,
    @SerializedName("count")
    val count: Int
)
