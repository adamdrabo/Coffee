package com.adamdrabo.coffee.ui.theme.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.adamdrabo.coffee.data.Cart
import com.adamdrabo.coffee.ui.theme.component.CartItemRow
import com.adamdrabo.coffee.ui.theme.component.HeaderCart
import com.adamdrabo.coffee.ui.theme.component.PayButton
import com.adamdrabo.coffee.ui.theme.component.PriceSummary

@Composable
fun CartScreen(
    onBack: () -> Unit,
    onPay: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxSize()) {
        HeaderCart(
            cartCount = Cart.count(),
            onGoBack = onBack,
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 16.dp)
        )
        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(horizontal = 24.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(Cart.items) { item ->
                CartItemRow(
                    item = item,
                    onIncrease = { Cart.increaseQuantity(item) },
                    onDecrease = { Cart.decreaseQuantity(item) }
                )
            }
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = MaterialTheme.colorScheme.surface,
                    shape = RoundedCornerShape(20.dp)
                ) {
                    PriceSummary(
                        subTotal = Cart.subTotal,
                        tps = Cart.tps,
                        tvq = Cart.tvq,
                        total = Cart.total,
                        modifier = Modifier.padding(20.dp)
                    )
                }
            }
        }
        PayButton(
            total = Cart.total,
            enabled = Cart.items.isNotEmpty(),
            onPay = onPay,
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 16.dp)
        )
    }
}
