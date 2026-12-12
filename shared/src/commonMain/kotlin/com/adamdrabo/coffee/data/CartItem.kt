package com.adamdrabo.coffee.data

data class CartItem(
    val beverage: CoffeeType,
    val size: CoffeeSize,
    val quantity: Int,
) {
    val unitPrice: Double
        get() = beverage.priceFor(size)

    val lineTotal: Double
        get() = quantity * unitPrice
}
