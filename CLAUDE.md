# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## 项目概述

电商商品列表 Android 示例应用，使用 FakeStore API (https://fakestoreapi.com) 作为数据源。

## 构建与运行

```bash
# 构建（需要 Android SDK）
./gradlew assembleDebug

# 运行单元测试
./gradlew test

# 运行 Android 仪器测试
./gradlew connectedAndroidTest

# 清理构建
./gradlew clean
```

项目需通过 Android Studio 打开运行到设备/模拟器上。Gradle 8.5，AGP 8.2.2，Kotlin 1.9.22，Java 17。

## 架构

MVVM + Clean Architecture，三层结构：

- **domain/** — 纯 Kotlin，无框架依赖。定义 `Product` 领域模型、`ProductRepository` 接口、各 UseCase（每个 UseCase 封装单一业务操作，通过 `operator fun invoke` 调用）
- **data/** — 实现层。`ProductRepositoryImpl` 整合远程和本地数据源，并通过扩展函数完成 `ProductDto ↔ Product ↔ FavoriteProduct` 的映射（映射函数定义在 `ProductRepositoryImpl.kt` 底部）
- **ui/** — ViewModel + Compose Screen。ViewModel 通过 Hilt 注入 UseCase，UI 层不直接访问 Repository

### 依赖注入

Hilt 管理所有依赖，三个 Module 分散在对应包中：
- `data/remote/NetworkModule` — OkHttpClient + Retrofit + ProductApiService
- `data/local/DatabaseModule` — Room Database + DAO
- `data/repository/RepositoryModule` — `@Binds` 将 `ProductRepositoryImpl` 绑定到 `ProductRepository` 接口

### 导航

`ui/navigation/ShopNavHost.kt` 中定义三个路由：`product_list`（起始页）、`product_detail/{productId}`、`favorites`。使用 Compose Navigation，页面间通过 lambda 回调传递导航事件。

### 数据流

- 商品数据：Retrofit (FakeStore API) → ProductDto → Product（领域模型）
- 收藏功能：Room (`favorites` 表) → FavoriteProduct → Product，DAO 返回 `Flow` 实现响应式更新
- 搜索：从网络获取全量数据后本地 `filter` 匹配标题

## 关键约定

- 包名：`com.example.shoplistapp`
- DTO / Entity 与 Domain Model 之间的转换使用扩展函数，集中在 `ProductRepositoryImpl.kt`
- Room 数据库名：`shop_list_db`，当前仅 `favorites` 一张表，version 1
- Compose 使用 Material 3，主题定义在 `ui/theme/Theme.kt`
- 图片加载使用 Coil 3（coil-compose + coil-network-okhttp）
