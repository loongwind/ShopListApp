package com.example.shoplistapp.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

// 主色调
val Primary = Color(0xFFFF6B35)
val OnPrimary = Color.White
val PrimaryContainer = Color(0xFFFFDBC5)
val OnPrimaryContainer = Color(0xFF5E1500)

val Secondary = Color(0xFF4A90D9)
val OnSecondary = Color.White

val Tertiary = Color(0xFF2ECC71)

val Background = Color(0xFFFFFBFF)
val OnBackground = Color(0xFF201A17)
val Surface = Color(0xFFFFFBFF)
val OnSurface = Color(0xFF201A17)

@Composable
fun ShopListAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> darkColorScheme(
            primary = Primary,
            secondary = Secondary,
            tertiary = Tertiary
        )
        else -> lightColorScheme(
            primary = Primary,
            onPrimary = OnPrimary,
            primaryContainer = PrimaryContainer,
            onPrimaryContainer = OnPrimaryContainer,
            secondary = Secondary,
            onSecondary = OnSecondary,
            tertiary = Tertiary,
            background = Background,
            onBackground = OnBackground,
            surface = Surface,
            onSurface = OnSurface
        )
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography(),
        content = content
    )
}
