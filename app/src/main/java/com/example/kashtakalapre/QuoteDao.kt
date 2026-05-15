package com.example.kashtakalapre

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.kashtakalapre.Quote

@Dao
interface QuoteDao {
    @Insert
    suspend fun insertQuote(quote: Quote)

    @Query("SELECT * FROM quotes ORDER BY id DESC")
    suspend fun getAllQuotes(): List<Quote>

    @Query("DELETE FROM quotes")
    suspend fun deleteAll()
}