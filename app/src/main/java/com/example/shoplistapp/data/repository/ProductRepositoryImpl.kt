package com.example.shoplistapp.data.repository

import com.example.shoplistapp.data.local.FavoriteProduct
import com.example.shoplistapp.data.local.FavoriteProductDao
import com.example.shoplistapp.data.remote.ProductApiService
import com.example.shoplistapp.domain.model.Product
import com.example.shoplistapp.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject

/**
 * 商品仓库实现类
 * 整合远程数据（Retrofit）和本地数据（Room），实现离线收藏功能
 * 网络请求失败时使用本地 Mock 数据作为 fallback
 */
class ProductRepositoryImpl @Inject constructor(
    private val apiService: ProductApiService,
    private val favoriteDao: FavoriteProductDao
) : ProductRepository {

    /** 获取所有商品（从网络，失败时使用 Mock 数据） */
    override suspend fun getProducts(): List<Product> {
        return try {
            apiService.getProducts().map { it.toDomain() }
        } catch (e: Exception) {
            mockProducts
        }
    }

    /** 获取商品详情 */
    override suspend fun getProductById(id: Int): Product {
        return try {
            apiService.getProductById(id).toDomain()
        } catch (e: Exception) {
            mockProducts.first { it.id == id }
        }
    }

    /** 获取所有分类 */
    override suspend fun getCategories(): List<String> {
        return try {
            apiService.getCategories()
        } catch (e: Exception) {
            mockProducts.map { it.category }.distinct()
        }
    }

    /** 按分类获取商品 */
    override suspend fun getProductsByCategory(category: String): List<Product> {
        return try {
            apiService.getProductsByCategory(category).map { it.toDomain() }
        } catch (e: Exception) {
            mockProducts.filter { it.category == category }
        }
    }

    /** 获取收藏列表（从本地数据库，Flow 响应式） */
    override fun getFavorites(): Flow<List<Product>> {
        return favoriteDao.getAllFavorites().map { list ->
            list.map { it.toDomain() }
        }
    }

    /** 检查是否已收藏 */
    override fun isFavorite(productId: Int): Flow<Boolean> {
        return favoriteDao.isFavorite(productId)
    }

    /** 切换收藏状态 */
    override suspend fun toggleFavorite(product: Product) {
        val isFav = favoriteDao.isFavorite(product.id)
        val current = isFav.first()
        if (current) {
            favoriteDao.removeFavoriteById(product.id)
        } else {
            favoriteDao.addFavorite(product.toLocal())
        }
    }

    /** 搜索商品（从网络获取后在本地过滤标题） */
    override suspend fun searchProducts(query: String): List<Product> {
        val all = try {
            apiService.getProducts().map { it.toDomain() }
        } catch (e: Exception) {
            mockProducts
        }
        return if (query.isBlank()) all
        else all.filter { it.title.contains(query, ignoreCase = true) }
    }
}

// ========== 本地 Mock 数据（FakeStoreAPI 不可用时的 fallback） ==========

private val mockProducts = listOf(
    Product(1, "Essence Mascara Lash Princess", 9.99,
        "A popular mascara known for its volumizing and lengthening effects. Achieve dramatic lashes with this long-lasting and cruelty-free formula.",
        "beauty", "https://cdn.dummyjson.com/product-images/beauty/essence-mascara-lash-princess/thumbnail.webp", 2.6, 256),
    Product(2, "Eyeshadow Palette with Mirror", 19.99,
        "Offers a versatile range of eyeshadow shades for creating stunning eye looks. With a built-in mirror for on-the-go makeup application.",
        "beauty", "https://cdn.dummyjson.com/product-images/beauty/eyeshadow-palette-with-mirror/thumbnail.webp", 2.9, 286),
    Product(3, "Powder Canister", 14.99,
        "A finely milled setting powder designed to set makeup and control shine. Provides a smooth and matte finish.",
        "beauty", "https://cdn.dummyjson.com/product-images/beauty/powder-canister/thumbnail.webp", 4.6, 463),
    Product(4, "Red Lipstick", 12.99,
        "A classic and bold choice for adding a pop of color to your lips. Creamy and pigmented formula for a vibrant finish.",
        "beauty", "https://cdn.dummyjson.com/product-images/beauty/red-lipstick/thumbnail.webp", 4.4, 436),
    Product(5, "Red Nail Polish", 8.99,
        "Offers a rich and glossy red hue for vibrant and polished nails. Quick-drying formula provides a salon-quality finish.",
        "beauty", "https://cdn.dummyjson.com/product-images/beauty/red-nail-polish/thumbnail.webp", 4.3, 432),
    Product(6, "Calvin Klein CK One", 49.99,
        "A classic unisex fragrance, known for its fresh and clean scent. Perfect for everyday wear.",
        "fragrances", "https://cdn.dummyjson.com/product-images/fragrances/calvin-klein-ck-one/thumbnail.webp", 4.4, 437),
    Product(7, "Chanel Coco Noir Eau De", 129.99,
        "An elegant and mysterious fragrance, featuring notes of grapefruit, rose, and sandalwood.",
        "fragrances", "https://cdn.dummyjson.com/product-images/fragrances/chanel-coco-noir-eau-de/thumbnail.webp", 4.3, 426),
    Product(8, "Dior J'adore", 89.99,
        "A luxurious and floral fragrance, known for its blend of ylang-ylang, rose, and jasmine.",
        "fragrances", "https://cdn.dummyjson.com/product-images/fragrances/dior-j'adore/thumbnail.webp", 3.8, 380),
    Product(9, "Dolce Shine Eau de", 69.99,
        "A vibrant and fruity fragrance, featuring notes of grapefruit, jasmine, and vanilla.",
        "fragrances", "https://cdn.dummyjson.com/product-images/fragrances/dolce-shine-eau-de/thumbnail.webp", 4.0, 396),
    Product(10, "Gucci Bloom Eau de", 79.99,
        "A floral and captivating fragrance, with notes of tuberose, jasmine, and rangoon creeper.",
        "fragrances", "https://cdn.dummyjson.com/product-images/fragrances/gucci-bloom-eau-de/thumbnail.webp", 2.7, 274),
    Product(11, "Annibale Colombo Bed", 1899.99,
        "A luxurious and elegant bed frame, crafted with high-quality materials for lasting comfort and style.",
        "furniture", "https://cdn.dummyjson.com/product-images/furniture/annibale-colombo-bed/thumbnail.webp", 4.8, 476),
    Product(12, "Annibale Colombo Sofa", 2499.99,
        "A sophisticated and comfortable seating option, featuring premium upholstery and timeless design.",
        "furniture", "https://cdn.dummyjson.com/product-images/furniture/annibale-colombo-sofa/thumbnail.webp", 3.9, 392),
    Product(13, "Bedside Table African Cherry", 299.99,
        "A stylish and functional addition to your bedroom. Made from African cherry wood with a warm finish.",
        "furniture", "https://cdn.dummyjson.com/product-images/furniture/bedside-table-african-cherry/thumbnail.webp", 2.9, 287),
    Product(14, "Knoll Saarinen Executive Conference Chair", 499.99,
        "A modern and ergonomic chair, perfect for conference rooms and executive offices.",
        "furniture", "https://cdn.dummyjson.com/product-images/furniture/knoll-saarinen-executive-conference-chair/thumbnail.webp", 4.9, 488),
    Product(15, "Wooden Bathroom Sink With Mirror", 799.99,
        "A unique and stylish addition to your bathroom. Crafted from natural wood with a sleek mirror.",
        "furniture", "https://cdn.dummyjson.com/product-images/furniture/wooden-bathroom-sink-with-mirror/thumbnail.webp", 3.6, 359),
    Product(16, "Apple", 1.99,
        "Fresh and crisp apples, perfect for snacking or incorporating into various recipes.",
        "groceries", "https://cdn.dummyjson.com/product-images/groceries/apple/thumbnail.webp", 4.2, 419),
    Product(17, "Beef Steak", 12.99,
        "High-quality beef steak, great for grilling or cooking to your preferred level of doneness.",
        "groceries", "https://cdn.dummyjson.com/product-images/groceries/beef-steak/thumbnail.webp", 4.5, 447),
    Product(18, "Cat Food", 8.99,
        "Nutritious cat food formulated to meet the dietary needs of your feline friend.",
        "groceries", "https://cdn.dummyjson.com/product-images/groceries/cat-food/thumbnail.webp", 3.1, 313),
    Product(19, "Chicken Meat", 9.99,
        "Fresh and tender chicken meat, suitable for various culinary preparations.",
        "groceries", "https://cdn.dummyjson.com/product-images/groceries/chicken-meat/thumbnail.webp", 3.2, 319),
    Product(20, "Cooking Oil", 4.99,
        "Versatile cooking oil suitable for frying, sautéing, and various culinary applications.",
        "groceries", "https://cdn.dummyjson.com/product-images/groceries/cooking-oil/thumbnail.webp", 4.8, 480)
)

// ========== DTO / Entity ↔ Domain Model 的映射扩展函数 ==========

/** DTO → 领域模型 */
fun com.example.shoplistapp.data.remote.ProductDto.toDomain(): Product {
    return Product(
        id = id,
        title = title,
        price = price,
        description = description,
        category = category,
        image = image,
        rating = rating.rate,
        ratingCount = rating.count
    )
}

/** 领域模型 → 本地实体 */
fun Product.toLocal(): FavoriteProduct {
    return FavoriteProduct(
        id = id,
        title = title,
        price = price,
        description = description,
        image = image,
        category = category,
        rating = rating
    )
}

/** 本地实体 → 领域模型 */
fun FavoriteProduct.toDomain(): Product {
    return Product(
        id = id,
        title = title,
        price = price,
        description = description,
        category = category,
        image = image,
        rating = rating,
        ratingCount = 0,
        isFavorite = true
    )
}
