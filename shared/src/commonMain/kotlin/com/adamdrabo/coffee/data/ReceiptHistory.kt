package com.adamdrabo.coffee.data

import androidx.compose.runtime.mutableStateListOf

object ReceiptHistory {

    private val receiptHistory = mutableListOf<Receipt>()

    fun add(receipt: Receipt) {
        receiptHistory.add(receipt)
    }

    fun findReceipt(orderNumber: Int): Receipt? {

        return receiptHistory.firstOrNull { it.orderNumber == orderNumber }

    }

}