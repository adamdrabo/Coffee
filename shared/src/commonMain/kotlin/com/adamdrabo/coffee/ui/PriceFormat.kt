package com.adamdrabo.coffee.ui

import kotlin.math.roundToLong

fun formatPrice(amount: Double): String {
    val cents = (amount * 100).roundToLong()
    return "${cents / 100},${(cents % 100).toString().padStart(2, '0')} $"
}
