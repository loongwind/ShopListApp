# ShopListApp

电商商品列表示例应用，演示如何使用 Claude Code 高效开发 Android 应用。

## 技术栈

- **语言**: Kotlin
- **UI**: Jetpack Compose + Material 3
- **架构**: MVVM + Clean Architecture
- **依赖注入**: Hilt
- **网络请求**: Retrofit + Kotlinx Serialization
- **本地存储**: Room
- **图片加载**: Coil
- **导航**: Compose Navigation

## 功能

- ✅ 商品列表（分页加载）
- ✅ 商品搜索
- ✅ 商品详情页
- ✅ 收藏功能

## 项目结构

```
app/src/main/java/com/example/shoplistapp/
├── data/
│   ├── local/          # Room 数据库、DAO、实体
│   ├── remote/         # Retrofit API、DTO、网络模块
│   └── repository/     # Repository 实现
├── di/                 # Hilt 依赖注入模块
├── domain/
│   ├── model/          # 领域模型
│   ├── repository/     # Repository 接口
│   └── usecase/        # 用例
├── ui/
│   ├── theme/          # Material 3 主题
│   ├── navigation/     # 导航路由
│   ├── screens/        # 页面
│   ├── components/     # 通用组件
│   └── viewmodel/      # ViewModel
└── ShopListApplication.kt
```

## 运行

1. 用 Android Studio 打开项目
2. 同步 Gradle
3. 运行 app 模块

## 许可

MIT License
