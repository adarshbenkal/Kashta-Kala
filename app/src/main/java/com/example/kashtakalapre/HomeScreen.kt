package com.example.kashtakalapre

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HomeScreen(
    onCatalogClick: () -> Unit,
    onEstimatorClick: () -> Unit,
    onPriceClick: () -> Unit,
    onPortfolioClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF8F0))
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Title
        Text(
            text = "🪵 Kashta-Kala",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF5D3A1A),
            modifier = Modifier.padding(bottom = 8.dp)
        )

        // Subtitle
        Text(
            text = "Digital Catalog for Carpenters",
            fontSize = 14.sp,
            color = Color(0xFF8B6347),
            modifier = Modifier.padding(bottom = 40.dp)
        )

        // Design Catalog Button
        HomeButton(
            text = "📷 Design Catalog",
            backgroundColor = Color(0xFF8B4513),
            onClick = onCatalogClick
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Material Estimator Button
        HomeButton(
            text = "📐 Material Estimator",
            backgroundColor = Color(0xFFA0522D),
            onClick = onEstimatorClick
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Price Quote Button
        HomeButton(
            text = "💰 Price Quote",
            backgroundColor = Color(0xFFCD853F),
            onClick = onPriceClick
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Portfolio Button
        HomeButton(
            text = "🗂️ My Portfolio",
            backgroundColor = Color(0xFFD2691E),
            onClick = onPortfolioClick
        )
    }
}

@Composable
fun HomeButton(
    text: String,
    backgroundColor: Color,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp),
        colors = ButtonDefaults.buttonColors(containerColor = backgroundColor)
    ) {
        Text(
            text = text,
            fontSize = 16.sp,
            color = Color.White,
            fontWeight = FontWeight.Medium
        )
    }
}