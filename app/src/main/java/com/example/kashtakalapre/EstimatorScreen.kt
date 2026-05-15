package com.example.kashtakalapre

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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun EstimatorScreen() {
    var length by remember { mutableStateOf("") }
    var width by remember { mutableStateOf("") }
    var height by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF8F0))
            .verticalScroll(rememberScrollState())
            .padding(24.dp)
    ) {
        Text(
            text = "📐 Material Estimator",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF5D3A1A),
            modifier = Modifier.padding(bottom = 24.dp)
        )

        // Length Input
        Text(
            text = "Length (in feet):",
            fontSize = 16.sp,
            color = Color(0xFF5D3A1A),
            modifier = Modifier.padding(bottom = 8.dp)
        )
        OutlinedTextField(
            value = length,
            onValueChange = { length = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            placeholder = { Text("e.g. 6") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
        )

        // Width Input
        Text(
            text = "Width (in feet):",
            fontSize = 16.sp,
            color = Color(0xFF5D3A1A),
            modifier = Modifier.padding(bottom = 8.dp)
        )
        OutlinedTextField(
            value = width,
            onValueChange = { width = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            placeholder = { Text("e.g. 3") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
        )

        // Height Input
        Text(
            text = "Height (in feet):",
            fontSize = 16.sp,
            color = Color(0xFF5D3A1A),
            modifier = Modifier.padding(bottom = 8.dp)
        )
        OutlinedTextField(
            value = height,
            onValueChange = { height = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp),
            placeholder = { Text("e.g. 4") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
        )

        // Calculate Button
        Button(
            onClick = {
                try {
                    val l = length.toDouble()
                    val w = width.toDouble()
                    val h = height.toDouble()

                    val surfaceArea = 2 * (l * w + w * h + l * h)
                    val woodNeeded = surfaceArea * 1.20
                    val volume = surfaceArea * 0.083

                    result = """
                        📦 Estimated Wood Required:
                        
                        Surface Area: ${String.format("%.2f", surfaceArea)} sq ft
                        Wood (with 20% waste): ${String.format("%.2f", woodNeeded)} sq ft
                        Approx Volume: ${String.format("%.2f", volume)} cu ft
                        
                        ✅ Ready for Price Quote!
                    """.trimIndent()
                } catch (e: Exception) {
                    result = "❌ Please enter all dimensions correctly"
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF8B4513))
        ) {
            Text(
                text = "Calculate Wood Needed",
                fontSize = 16.sp,
                color = Color.White,
                fontWeight = FontWeight.Medium
            )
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
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
        }
    }
}