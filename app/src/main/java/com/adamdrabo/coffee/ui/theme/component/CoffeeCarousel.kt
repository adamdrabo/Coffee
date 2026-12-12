package com.adamdrabo.coffee.ui.component

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import com.adamdrabo.coffee.data.CoffeeType
import com.adamdrabo.coffee.resources.Res
import com.adamdrabo.coffee.resources.americano_top_view
import com.adamdrabo.coffee.resources.cappuchino_top_view
import com.adamdrabo.coffee.resources.espresso_top_view
import com.adamdrabo.coffee.resources.latte_top_view
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource
import java.util.Locale
import kotlin.math.absoluteValue

@Composable
fun CoffeeCarousel(pagerState: PagerState, modifier: Modifier = Modifier) {
    val coffees = CoffeeType.entries

    HorizontalPager(
        state = pagerState,
        contentPadding = PaddingValues(horizontal = 65.dp),
        modifier = modifier
            .fillMaxWidth()
            .height(300.dp)
    ) { page ->
        val offset = (pagerState.currentPage - page) + pagerState.currentPageOffsetFraction
        val distance = offset.absoluteValue

        CoffeeCard(
            coffee = coffees[page],
            modifier = Modifier
                .zIndex(1f - distance)
                .padding(vertical = 4.dp)
                .fillMaxSize()
                .graphicsLayer {
                    val step = distance.coerceIn(0f, 1f)
                    translationX = offset.coerceIn(-1f, 1f) * (size.width - 46.dp.toPx())
                    scaleX = 1f - 0.06f * step
                    scaleY = 1f - 0.06f * step
                    alpha = (1f - 0.25f * step) * (2f - distance).coerceIn(0f, 1f)
                }
        )
    }
}

@Composable
private fun CoffeeCard(coffee: CoffeeType, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        shadowElevation = 6.dp
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(16.dp)),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(coffee.imageRes),
                    contentDescription = coffee.displayName(),
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = coffee.displayName(), style = MaterialTheme.typography.titleMedium)
                Text(
                    text = "%.2f $".format(Locale.CANADA_FRENCH, coffee.basePrice),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.secondary
                )
            }
        }
    }
}

private val CoffeeType.imageRes: DrawableResource
    get() = when (this) {
        CoffeeType.ESPRESSO -> Res.drawable.espresso_top_view
        CoffeeType.LATTE -> Res.drawable.latte_top_view
        CoffeeType.CAPPUCCINO -> Res.drawable.cappuchino_top_view
        CoffeeType.AMERICANO -> Res.drawable.americano_top_view
    }