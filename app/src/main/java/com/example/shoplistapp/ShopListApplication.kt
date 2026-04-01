package com.example.shoplistapp

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * Application 入口类
 * 使用 @HiltAndroidApp 触发 Hilt 代码生成
 */
@HiltAndroidApp
class ShopListApplication : Application()
