package com.example.shoplistapp.domain.model

/**
 * 分类领域模型
 */
data class Category(
    val name: String,
    val displayName: String  // 中文友好名称（可选，本示例直接用原始名）
)
