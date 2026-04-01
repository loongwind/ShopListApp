package com.example.shoplistapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.shoplistapp.ui.navigation.ShopNavHost
import com.example.shoplistapp.ui.theme.ShopListAppTheme
import dagger.hilt.android.AndroidEntryPoint

/**
 * 主 Activity —— 使用 @AndroidEntryPoint 让 Hilt 注入 ViewModel
 * enableEdgeToEdge() 启用全面屏沉浸模式
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ShopListAppTheme {
                // Surface 作为最外层容器，使用主题背景色
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // 导航宿主 —— 管理所有页面的路由跳转
                    ShopNavHost()
                }
            }
        }
    }
}
