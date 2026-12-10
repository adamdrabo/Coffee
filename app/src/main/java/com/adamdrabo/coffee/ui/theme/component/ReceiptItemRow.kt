package com.adamdrabo.coffee.ui.theme.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.adamdrabo.coffee.data.CartItem
import java.util.Locale

@Composable
fun ReceiptItemRow(
    item: CartItem,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Text(
                text = "${item.quantity} × ${item.beverage.displayName()}",
                style = MaterialTheme.typography.labelLarge
            )
            Text(
                text = "${item.size.displayName()} · ${item.size.ml} ml",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Text(
            text = "%.2f $".format(Locale.CANADA_FRENCH, item.lineTotal),
            style = MaterialTheme.typography.bodyLarge
        )
    }
}