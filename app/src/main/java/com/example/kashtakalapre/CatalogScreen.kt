package com.example.kashtakalapre

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class Design(
    val emoji: String,
    val name: String,
    val description: String
)

@Composable
fun CatalogScreen() {
    val designs = listOf(
        Design("🛋️", "Modern Sofa", "3-seater, L-shape, fabric finish\nWood: Teak / Sheesham"),
        Design("🛏️", "King Size Bed", "6x6 ft with storage drawers\nWood: Plywood + Veneer"),
        Design("🚪", "Wardrobe", "4-door sliding mirror wardrobe\nWood: MDF + Laminate"),
        Design("🪑", "Dining Chair Set", "Set of 6 with cushions\nWood: Rubber wood"),
        Design("📚", "Bookshelf", "5-tier open shelf unit\nWood: Pine / MDF"),
        Design("🍽️", "Dining Table", "6-seater glass top table\nWood: Engineered wood"),
        Design("🪞", "Dressing Table", "With mirror and 3 drawers\nWood: Plywood"),
        Design("🖥️", "Study Table", "L-shape with storage\nWood: MDF + Melamine"),
        Design("🛁", "Bathroom Vanity", "2-door under-sink cabinet\nWood: Marine Plywood"),
        Design("🏠", "TV Unit", "Wall-mounted with shelves\nWood: MDF + Acrylic")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF8F0))
    ) {
        Text(
            text = "Design Catalog",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF5D3A1A),
            modifier = Modifier.padding(16.dp)
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp)
        ) {
            items(designs) { design ->
                DesignCard(design)
            }
        }
    }
}

@Composable
fun DesignCard(design: Design) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFDEBD0)),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = design.emoji,
                fontSize = 48.sp,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            Text(
                text = design.name,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF5D3A1A),
                modifier = Modifier.padding(bottom = 4.dp)
            )

            Text(
                text = design.description,
                fontSize = 14.sp,
                color = Color(0xFF8B6347),
                textAlign = TextAlign.Center
            )
        }
    }
}