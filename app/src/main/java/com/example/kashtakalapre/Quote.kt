package com.example.kashtakalapre

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "quotes")
data class Quote(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val roomName: String = "",
    val woodSqFt: Double = 0.0,
    val laborCost: Double = 0.0,
    val materialCost: Double = 0.0,
    val totalCost: Double = 0.0,
    val date: String = ""
)