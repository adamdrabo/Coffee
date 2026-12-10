package com.adamdrabo.coffee.data

import kotlin.math.roundToInt

enum class Tax(val label: String, val rate: Double) {

    TPS("TPS", 0.05),
    TVQ("TVQ", 0.09975);

    fun calculateTax(subTotal: Double): Double {
        return (100.0 * (subTotal * rate)).roundToInt() / 100.0
    }
}