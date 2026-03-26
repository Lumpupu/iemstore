package com.example.iemstore1

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import java.text.NumberFormat

val AppPrimary = Color(0xFF000000)
val AppBackground = Color(0xFFF8F8F8)
val AppSurface = Color(0xFFFFFFFF)
val TextGray = Color(0xFF888888)

@Composable
fun IemStoreTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = AppPrimary,
            background = AppBackground,
            surface = AppSurface,
            onPrimary = Color.White,
            onBackground = Color.Black,
            onSurface = Color.Black
        ),
        content = content
    )
}

fun formatPrice(price: Double): String {
    val format = NumberFormat.getInstance()
    return "${format.format(price)} ₽"
}
