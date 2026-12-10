package com.adamdrabo.coffee.ui.theme.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import java.util.Locale

@Composable
fun PriceSummary(
    subTotal: Double,
    tps: Double,
    tvq: Double,
    total: Double,
    modifier: Modifier = Modifier,
    totalLabel: String = "Total"
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        PriceLine("Sous-total", subTotal)
        PriceLine("TPS (5 %)", tps)
        PriceLine("TVQ (9,975 %)", tvq)
        HorizontalDivider(color = MaterialTheme.colorScheme.outline)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Bottom
        ) {
            Text(
                text = totalLabel,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = formatPrice(total),
                style = MaterialTheme.typography.titleLarge
            )
        }
    }
}

@Composable
private fun PriceLine(label: String, amount: Double) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = formatPrice(amount),
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

private fun formatPrice(amount: Double): String =
    "%.2f $".format(Locale.CANADA_FRENCH, amount)


@Preview(showBackground = true)
@Composable
fun PrSummaryCart() {
    PriceSummary(
        12.99,
        0.05,
        0.09975,
        13.25
    )
}