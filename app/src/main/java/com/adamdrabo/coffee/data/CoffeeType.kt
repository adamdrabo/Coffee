package com.adamdrabo.coffee.data

import androidx.annotation.DrawableRes
import com.adamdrabo.coffee.R

enum class CoffeeType(val basePrice: Double, val description: String, @DrawableRes val imageRes: Int) {
    ESPRESSO(2.75, "Court et intense, pour bien commencer.", R.drawable.espresso_top_view),
    LATTE(4.25, "Espresso doux avec beaucoup de lait chaud.", R.drawable.latte_top_view),
    CAPPUCCINO(4.00, "Espresso, lait chaud et mousse épaisse.", R.drawable.cappuchino_top_view),
    AMERICANO(3.00, "Espresso allongé à l’eau chaude.", R.drawable.americano_top_view);

    fun displayName(): String {
        return when (this) {
            ESPRESSO -> "Espresso"
            LATTE -> "Latte"
            CAPPUCCINO -> "Cappuccino"
            AMERICANO -> "Americano"
        }
    }

    fun priceFor(size: CoffeeSize): Double {
        return basePrice + size.extraPrice
    }
}