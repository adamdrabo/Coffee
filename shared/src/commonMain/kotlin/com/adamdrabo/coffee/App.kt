package com.adamdrabo.coffee

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.adamdrabo.coffee.ui.theme.CoffeeTheme
import com.adamdrabo.coffee.ui.theme.screen.navigation.AppNavigation

@Composable
fun App() {
    CoffeeTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            AppNavigation(modifier = Modifier.padding(innerPadding))
        }
    }
}