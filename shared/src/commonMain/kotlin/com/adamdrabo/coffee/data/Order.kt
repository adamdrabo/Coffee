package com.adamdrabo.coffee.data

import kotlinx.datetime.LocalDateTime

data class Receipt(
    val orderList: List<CartItem>,
    val orderNumber: Int,
    val orderDate: LocalDateTime,
    val tps: Double,
    val tvq: Double
) {
    val subtotal: Double
        get() = orderList.sumOf { it.lineTotal }

    val total: Double
        get() = subtotal + tps + tvq
}