package com.adamdrabo.coffee.data

import java.time.LocalDateTime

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
