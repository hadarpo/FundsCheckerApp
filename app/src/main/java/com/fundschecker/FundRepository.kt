package com.fundschecker

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor

class FundRepository {
    
    private val apiKey = "YOUR_API_KEY_HERE" // Replace with actual Alpha Vantage API key
    private val baseUrl = "https://www.alphavantage.co/"
    
    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }
    
    private val httpClient = OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .build()
    
    private val retrofit = Retrofit.Builder()
        .baseUrl(baseUrl)
        .client(httpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
    
    private val apiService = retrofit.create(FundApiService::class.java)
    
    suspend fun getFundData(symbol: String): FundData = withContext(Dispatchers.IO) {
        if (apiKey == "YOUR_API_KEY_HERE") {
            // Return mock data for demo purposes
            return@withContext createMockFundData(symbol)
        }
        
        try {
            val response = apiService.getFundQuote(symbol = symbol, apiKey = apiKey)
            
            if (response.isSuccessful && response.body() != null) {
                val apiResponse = response.body()!!
                val quote = apiResponse.`Global Quote`
                
                if (quote != null) {
                    FundData(
                        symbol = quote.`01. symbol`,
                        name = symbol, // We'd need another API call for the full name
                        price = quote.`05. price`.toDoubleOrNull() ?: 0.0,
                        change = quote.`09. change`.toDoubleOrNull() ?: 0.0,
                        changePercent = quote.`10. change percent`.replace("%", "").toDoubleOrNull() ?: 0.0,
                        volume = quote.`06. volume`.toLongOrNull() ?: 0L,
                        marketCap = null // Would require overview API call
                    )
                } else {
                    throw Exception("No data found for symbol: $symbol")
                }
            } else {
                throw Exception("API request failed: ${response.message()}")
            }
        } catch (e: Exception) {
            throw Exception("Failed to fetch fund data: ${e.message}")
        }
    }
    
    private fun createMockFundData(symbol: String): FundData {
        // Mock data for demonstration
        val mockPrices = mapOf(
            "SPY" to 450.25,
            "QQQ" to 380.50,
            "VTI" to 220.75,
            "VXUS" to 60.30,
            "BND" to 85.40
        )
        
        val price = mockPrices[symbol.uppercase()] ?: (100..500).random().toDouble()
        val change = (-10..10).random().toDouble() + (Math.random() - 0.5) * 2
        val changePercent = (change / price) * 100
        
        return FundData(
            symbol = symbol.uppercase(),
            name = "$symbol Fund",
            price = price,
            change = change,
            changePercent = changePercent,
            volume = (1000000..10000000).random().toLong(),
            marketCap = (1000000000..100000000000).random().toLong()
        )
    }
}