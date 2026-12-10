package com.adamdrabo.coffee.ui.theme.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.adamdrabo.coffee.data.Cart
import com.adamdrabo.coffee.data.CoffeeSize
import com.adamdrabo.coffee.data.CoffeeType
import com.adamdrabo.coffee.ui.component.CoffeeCarousel
import com.adamdrabo.coffee.ui.theme.component.CoffeeSelector
import com.adamdrabo.coffee.ui.theme.component.HomeHeader
import com.adamdrabo.coffee.ui.theme.component.PriceBar
import com.adamdrabo.coffee.ui.theme.component.SizeSelector
import kotlinx.coroutines.launch

@Composable
fun HomeScreen(modifier: Modifier = Modifier, onCartClick: () -> Unit = {}) {
    val pagerState = rememberPagerState(
        initialPage = CoffeeType.LATTE.ordinal,
        pageCount = { CoffeeType.entries.size }
    )
    val scope = rememberCoroutineScope()
    val selectedCoffee = CoffeeType.entries[pagerState.currentPage]
    var selectedSize by remember { mutableStateOf(CoffeeSize.MEDIUM) }
    val price = selectedCoffee.priceFor(selectedSize)



    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        HomeHeader(
            cartCount = Cart.count(),
            onCartClick = onCartClick
        )

        CoffeeCarousel(pagerState = pagerState)

        CoffeeSelector(
            coffee = selectedCoffee,
            canGoPrevious = pagerState.currentPage > 0,
            canGoNext = pagerState.currentPage < CoffeeType.entries.size - 1,
            onPrevious = { scope.launch { pagerState.animateScrollToPage(pagerState.currentPage - 1) } },
            onNext = { scope.launch { pagerState.animateScrollToPage(pagerState.currentPage + 1) } }
        )

        SizeSelector(selectedSize = selectedSize, onSizeSelected = { selectedSize = it })

        Spacer(modifier = Modifier.weight(1f))

        PriceBar(price = price, onAddClick = { Cart.addItem(selectedCoffee, selectedSize) })
    }
}
