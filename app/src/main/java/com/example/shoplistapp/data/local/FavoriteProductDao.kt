package com.example.shoplistapp.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

/**
 * Room DAO —— 收藏商品的数据访问对象
 * 使用 Flow 实现响应式数据流，当数据变化时自动通知 UI
 */
@Dao
interface FavoriteProductDao {

    /** 获取所有收藏商品（按收藏顺序倒序） */
    @Query("SELECT * FROM favorites ORDER BY id DESC")
    fun getAllFavorites(): Flow<List<FavoriteProduct>>

    /** 根据 ID 查询是否已收藏 */
    @Query("SELECT EXISTS(SELECT 1 FROM favorites WHERE id = :productId)")
    fun isFavorite(productId: Int): Flow<Boolean>

    /** 添加收藏（冲突时替换） */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addFavorite(product: FavoriteProduct)

    /** 取消收藏 */
    @Delete
    suspend fun removeFavorite(product: FavoriteProduct)

    /** 根据 ID 取消收藏 */
    @Query("DELETE FROM favorites WHERE id = :productId")
    suspend fun removeFavoriteById(productId: Int)
}
