package com.example.shoplistapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.shoplistapp.ui.screens.detail.ProductDetailScreen
import com.example.shoplistapp.ui.screens.favorites.FavoriteScreen
import com.example.shoplistapp.ui.screens.productlist.ProductListScreen

/**
 * 导航路由定义
 */
sealed class Screen(val route: String) {
    data object ProductList : Screen("product_list")
    data object ProductDetail : Screen("product_detail/{productId}") {
        /** 创建带参数的路由 */
        fun createRoute(productId: Int) = "product_detail/$productId"
    }
    data object Favorites : Screen("favorites")
}

/**
 * 导航宿主 —— 根据路由渲染对应页面
 */
@Composable
fun ShopNavHost(
    navController: NavHostController = androidx.navigation.compose.rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Screen.ProductList.route
    ) {
        // 商品列表页
        composable(Screen.ProductList.route) {
            ProductListScreen(
                onProductClick = { productId ->
                    navController.navigate(Screen.ProductDetail.createRoute(productId))
                },
                onFavoriteClick = {
                    navController.navigate(Screen.Favorites.route)
                }
            )
        }

        // 商品详情页
        composable(
            route = Screen.ProductDetail.route,
            arguments = listOf(
                navArgument("productId") { type = NavType.IntType }
            )
        ) {
            ProductDetailScreen(
                onBackClick = { navController.popBackStack() }
            )
        }

        // 收藏列表页
        composable(Screen.Favorites.route) {
            FavoriteScreen(
                onBackClick = { navController.popBackStack() },
                onProductClick = { productId ->
                    navController.navigate(Screen.ProductDetail.createRoute(productId))
                }
            )
        }
    }
}
