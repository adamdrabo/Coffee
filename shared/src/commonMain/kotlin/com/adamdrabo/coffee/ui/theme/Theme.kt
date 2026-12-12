package com.adamdrabo.coffee.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val CoffeeColorScheme = lightColorScheme(
    primary = DarkRoast,
    onPrimary = Gold,
    secondary = Caramel,
    onSecondary = Cream,
    background = Latte,
    onBackground = Espresso,
    surface = Cream,
    onSurface = Espresso,
    surfaceVariant = Biscuit,
    onSurfaceVariant = Mocha,
    outline = Sand
)

@Composable
fun CoffeeTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = CoffeeColorScheme,
        typography = coffeeTypography(),
        content = content
    )
}