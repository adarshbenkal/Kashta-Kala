package com.example.kashtakalapre

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun PriceQuoteScreen(context: Context) {
    var roomName by remember { mutableStateOf("") }
    var wood by remember { mutableStateOf("") }
    var material by remember { mutableStateOf("") }
    var labour by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }
    var showSaveButton by remember { mutableStateOf(false) }

    var totalCost by remember { mutableStateOf(0.0) }
    var woodSqFt by remember { mutableStateOf(0.0) }
    var materialCost by remember { mutableStateOf(0.0) }
    var laborCost by remember { mutableStateOf(0.0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF8F0))
            .verticalScroll(rememberScrollState())
            .padding(24.dp)
    ) {
        Text(
            text = "💰 Price Quote",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF5D3A1A),
            modifier = Modifier.padding(bottom = 24.dp)
        )

        // Room Name Input
        Text(
            text = "Room / Item Name:",
            fontSize = 16.sp,
            color = Color(0xFF5D3A1A),
            modifier = Modifier.padding(bottom = 8.dp)
        )
        OutlinedTextField(
            value = roomName,
            onValueChange = { roomName = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            placeholder = { Text("e.g. Bedroom Wardrobe") }
        )

        // Wood Required Input
        Text(
            text = "Wood Required (sq ft):",
            fontSize = 16.sp,
            color = Color(0xFF5D3A1A),
            modifier = Modifier.padding(bottom = 8.dp)
        )
        OutlinedTextField(
            value = wood,
            onValueChange = { wood = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            placeholder = { Text("e.g. 120") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
        )

        // Material Cost Input
        Text(
            text = "Material Cost per sq ft (₹):",
            fontSize = 16.sp,
            color = Color(0xFF5D3A1A),
            modifier = Modifier.padding(bottom = 8.dp)
        )
        OutlinedTextField(
            value = material,
            onValueChange = { material = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            placeholder = { Text("e.g. 80") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
        )

        // Labour Charge Input
        Text(
            text = "Labour Charge (₹):",
            fontSize = 16.sp,
            color = Color(0xFF5D3A1A),
            modifier = Modifier.padding(bottom = 8.dp)
        )
        OutlinedTextField(
            value = labour,
            onValueChange = { labour = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp),
            placeholder = { Text("e.g. 5000") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
        )

        // Generate Quote Button
        Button(
            onClick = {
                try {
                    woodSqFt = wood.toDouble()
                    materialCost = material.toDouble()
                    laborCost = labour.toDouble()

                    val materialTotal = woodSqFt * materialCost
                    totalCost = materialTotal + laborCost

                    result = """
                        📋 Quote for: $roomName
                        
                        Wood: $woodSqFt sq ft
                        Material Cost: ₹${String.format("%.2f", materialTotal)}
                        Labour: ₹${String.format("%.2f", laborCost)}
                        ─────────────────
                        Total: ₹${String.format("%.2f", totalCost)}
                    """.trimIndent()
                    showSaveButton = true
                } catch (e: Exception) {
                    result = "❌ Fill all fields correctly"
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF8B4513))
        ) {
            Text("Generate Quote", fontSize = 16.sp, color = Color.White, fontWeight = FontWeight.Medium)
        }

        // Save Button
        if (showSaveButton) {
            val coroutineScope = rememberCoroutineScope()

            Button(
                onClick = {
                    val quote = Quote(
                        roomName = roomName,
                        woodSqFt = woodSqFt,
                        laborCost = laborCost,
                        materialCost = materialCost,
                        totalCost = totalCost,
                        date = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(Date())
                    )

                    coroutineScope.launch {
                        AppDatabase.getInstance(context).quoteDao().insertQuote(quote)
                    }

                    result += "\n✅ Quote Saved!"
                    showSaveButton = false
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .padding(top = 12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFA0522D))
            ) {
                Text("💾 Save Quote", fontSize = 16.sp, color = Color.White, fontWeight = FontWeight.Medium)
            }
        }
        // Result Display
        if (result.isNotEmpty()) {
            Text(
                text = result,
                fontSize = 16.sp,
                color = Color(0xFF5D3A1A),
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 24.dp),
                textAlign = TextAlign.Center
            )
        }
    }
}