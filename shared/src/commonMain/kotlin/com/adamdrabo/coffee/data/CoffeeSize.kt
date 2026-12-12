package com.adamdrabo.coffee.data

enum class CoffeeSize(val ml: Int, val extraPrice: Double) {
    SMALL(237, 0.0),
    MEDIUM(355, 0.60),
    LARGE(473, 1.10);

    fun displayName(): String {
        return when (this) {
            SMALL -> "Petit"
            MEDIUM -> "Moyen"
            LARGE -> "Grand"
        }
    }
}