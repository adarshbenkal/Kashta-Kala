package com.example.kashtakalapre

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Catalog : Screen("catalog")
    object Estimator : Screen("estimator")
    object PriceQuote : Screen("price_quote")
    object Portfolio : Screen("portfolio")
}