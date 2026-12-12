package com.adamdrabo.coffee.ui.theme.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.adamdrabo.coffee.data.ReceiptHistory
import com.adamdrabo.coffee.ui.theme.component.PriceSummary
import com.adamdrabo.coffee.ui.theme.component.ReceiptHeader
import com.adamdrabo.coffee.ui.theme.component.ReceiptItemRow


@Composable
fun ReceiptScreen(
    orderNumber: Int,
    onNewOrder: () -> Unit,
    modifier: Modifier = Modifier
) {
    val receipt = ReceiptHistory.findReceipt(orderNumber)

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        if (receipt == null) {
            Text(
                text = "Reçu introuvable",
                style = MaterialTheme.typography.headlineMedium
            )
            Spacer(modifier = Modifier.weight(1f))
        } else {
            ReceiptHeader(
                orderNumber = receipt.orderNumber,
                orderDate = receipt.orderDate
            )
            LazyColumn(modifier = Modifier.weight(1f)) {
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        color = MaterialTheme.colorScheme.surface,
                        shape = RoundedCornerShape(20.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp),
                            verticalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            Text(
                                text = "REÇU",
                                style = MaterialTheme.typography.labelLarge,
                                fontSize = 13.sp,
                                letterSpacing = 1.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            receipt.orderList.forEach { item ->
                                ReceiptItemRow(item = item)
                            }
                            HorizontalDivider(color = MaterialTheme.colorScheme.outline)
                            PriceSummary(
                                subTotal = receipt.subtotal,
                                tps = receipt.tps,
                                tvq = receipt.tvq,
                                total = receipt.total,
                                totalLabel = "Total payé"
                            )
                        }
                    }
                }
            }
        }
        Button(
            onClick = onNewOrder,
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
        ) {
            Text(
                text = "Nouvelle commande",
                style = MaterialTheme.typography.labelLarge
            )
        }
    }
}