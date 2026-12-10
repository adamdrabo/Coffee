package com.adamdrabo.coffee.ui.theme.component

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.adamdrabo.coffee.data.CoffeeSize

@Composable
fun SizeSelector(
    selectedSize: CoffeeSize,
    onSizeSelected: (CoffeeSize) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(text = "Format", style = MaterialTheme.typography.labelLarge)
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            CoffeeSize.entries.forEach { size ->
                val shape = RoundedCornerShape(14.dp)
                val buttonModifier = Modifier.weight(1f).height(64.dp)
                if (size == selectedSize) {
                    Button(onClick = { onSizeSelected(size) }, modifier = buttonModifier, shape = shape) {
                        SizeLabel(size)
                    }
                } else {
                    OutlinedButton(
                        onClick = { onSizeSelected(size) },
                        modifier = buttonModifier,
                        shape = shape,
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = MaterialTheme.colorScheme.surface,
                            contentColor = MaterialTheme.colorScheme.onSurface
                        ),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        SizeLabel(size)
                    }
                }
            }
        }
    }
}

@Composable
private fun SizeLabel(size: CoffeeSize) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = size.displayName(), fontWeight = FontWeight.SemiBold)
        Text(text = "${size.ml} ml", style = MaterialTheme.typography.bodyMedium)
    }
}