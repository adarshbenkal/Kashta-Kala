package com.example.kashtakalapre

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kashtakalapre.AppDatabase
import com.example.kashtakalapre.Quote

@Composable
fun PortfolioScreen(context: Context) {
    var quotes by remember { mutableStateOf<List<Quote>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }

    LaunchedEffect(Unit) {
        quotes = AppDatabase.getInstance(context).quoteDao().getAllQuotes()
        isLoading = false
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF8F0))
    ) {
        Text(
            text = "🗂️ My Portfolio (Saved Quotes)",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF5D3A1A),
            modifier = Modifier.padding(16.dp)
        )

        if (isLoading) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Loading quotes...", fontSize = 16.sp, color = Color(0xFF5D3A1A))
            }
        } else if (quotes.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("No quotes saved yet", fontSize = 16.sp, color = Color(0xFF8B6347))
            }
        } else {
            LazyColumn(modifier = Modifier.fillMaxSize().padding(8.dp)) {
                items(quotes) { quote -> QuoteCard(quote) }
            }
        }
    }
}

@Composable
fun QuoteCard(quote: Quote) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(8.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFDEBD0)),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
            Text("📦 ${quote.roomName}", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color(0xFF5D3A1A))
            Text("Wood: ${quote.woodSqFt} sq ft | Labour: ₹${quote.laborCost}", fontSize = 14.sp, color = Color(0xFF8B6347), modifier = Modifier.padding(top = 4.dp))
            Text("Total: ₹${String.format("%.2f", quote.totalCost)}", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color(0xFF8B4513), modifier = Modifier.padding(top = 4.dp))
            Text("📅 ${quote.date}", fontSize = 12.sp, color = Color(0xFFA0522D), modifier = Modifier.padding(top = 4.dp))
        }
    }
}