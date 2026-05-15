package com.example.kashtakalapre

import com.example.kashtakalapre.Screen
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.kashtakalapre.CatalogScreen
import com.example.kashtakalapre.EstimatorScreen
import com.example.kashtakalapre.HomeScreen
import com.example.kashtakalapre.PriceQuoteScreen
import com.example.kashtakalapre.ui.theme.KashtaKalaTheme
import com.example.kashtakalapre.PortfolioScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            KashtaKalaTheme {
                val navController = rememberNavController()
                KashtaKalaApp(navController)
            }
        }
    }
}

@Composable
fun KashtaKalaApp(navController: NavHostController) {
    Scaffold(modifier = Modifier.fillMaxSize()) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.fillMaxSize()
        ) {
            composable(Screen.Home.route) {
                HomeScreen(
                    onCatalogClick = { navController.navigate(Screen.Catalog.route) },
                    onEstimatorClick = { navController.navigate(Screen.Estimator.route) },
                    onPriceClick = { navController.navigate(Screen.PriceQuote.route) },
                    onPortfolioClick = { navController.navigate(Screen.Portfolio.route) }
                )
            }

            composable(Screen.Catalog.route) {
                CatalogScreen()
            }

            composable(Screen.Estimator.route) {
                EstimatorScreen()
            }

            composable(Screen.PriceQuote.route) {
                val context = androidx.compose.ui.platform.LocalContext.current
                PriceQuoteScreen(context)
            }

            composable(Screen.Portfolio.route) {
                val context = androidx.compose.ui.platform.LocalContext.current
                PortfolioScreen(context)
            }
        }
    }
}