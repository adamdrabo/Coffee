package com.adamdrabo.coffee.data

import androidx.compose.runtime.mutableStateListOf
import kotlin.math.roundToInt
import kotlin.time.Clock
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime

object Cart {
    private val listOfArticle = mutableStateListOf<CartItem>()
    val items: List<CartItem>
        get() = listOfArticle

    val subTotal: Double
        get() = listOfArticle.sumOf { it.lineTotal }

    val tps: Double
        get() = Tax.TPS.calculateTax(subTotal)

    val tvq: Double
        get() = Tax.TVQ.calculateTax(subTotal)

    val total: Double
        get() = ((subTotal + tps + tvq) * 100.0).roundToInt() / 100.0

    private var currentOrderNumber = (1000..99999).random()

    fun addItem(coffee: CoffeeType, size: CoffeeSize) {
        val index = listOfArticle.indexOfFirst { it.beverage == coffee && it.size == size }

        if (index != -1) {
            val existingItem = listOfArticle[index]
            listOfArticle[index] = existingItem.copy(quantity = existingItem.quantity + 1)
        } else {
            listOfArticle.add(CartItem(beverage = coffee, size = size, quantity = 1))
        }
    }

    fun increaseQuantity(item: CartItem) {
        val index = listOfArticle.indexOfFirst { it.beverage == item.beverage && it.size == item.size }
        if (index != -1) {
            val currentItem = listOfArticle[index]
            listOfArticle[index] = currentItem.copy(quantity = currentItem.quantity + 1)
        }
    }

    fun decreaseQuantity(item: CartItem) {
        val index = listOfArticle.indexOfFirst { it.beverage == item.beverage && it.size == item.size }
        if (index != -1) {
            val currentItem = listOfArticle[index]
            if (currentItem.quantity > 1) {
                listOfArticle[index] = currentItem.copy(quantity = currentItem.quantity - 1)
            } else {
                listOfArticle.removeAt(index)
            }
        }
    }

    fun checkout(): Receipt {
        require(listOfArticle.isNotEmpty()) { "Le panier ne peut pas être vide lors du paiement." }

        val receipt = Receipt(
            orderList = listOfArticle.toList(),
            orderNumber = currentOrderNumber++,
            orderDate = Clock.System.now().toLocalDateTime(TimeZone.currentSystemDefault()),
            tps = tps,
            tvq = tvq
        )
        listOfArticle.clear()
        ReceiptHistory.add(receipt)
        return receipt
    }

    fun count(): Int {
        return listOfArticle.sumOf { it.quantity }
    }
}