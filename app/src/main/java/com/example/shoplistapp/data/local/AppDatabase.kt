package com.example.shoplistapp.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

/**
 * Room 数据库定义
 * exportSchema = false 表示不导出 Schema 文件（生产环境建议设为 true）
 */
@Database(
    entities = [FavoriteProduct::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    /** 提供 FavoriteProductDao 实例 */
    abstract fun favoriteProductDao(): FavoriteProductDao
}
