package com.adamdrabo.coffee.data

enum class CoffeeType(val basePrice: Double, val description: String) {
    ESPRESSO(2.75, "Court et intense, pour bien commencer."),
    LATTE(4.25, "Espresso doux avec beaucoup de lait chaud."),
    CAPPUCCINO(4.00, "Espresso, lait chaud et mousse épaisse."),
    AMERICANO(3.00, "Espresso allongé à l’eau chaude.");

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