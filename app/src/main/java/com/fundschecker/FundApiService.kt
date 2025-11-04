package com.fundschecker

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface FundApiService {
    
    @GET("query")
    suspend fun getFundQuote(
        @Query("function") function: String = "GLOBAL_QUOTE",
        @Query("symbol") symbol: String,
        @Query("apikey") apiKey: String
    ): Response<ApiResponse>
    
    @GET("query") 
    suspend fun getFundOverview(
        @Query("function") function: String = "OVERVIEW",
        @Query("symbol") symbol: String,
        @Query("apikey") apiKey: String
    ): Response<FundOverviewResponse>
}

data class ApiResponse(
    val `Global Quote`: GlobalQuote?
)

data class GlobalQuote(
    val `01. symbol`: String,
    val `02. open`: String,
    val `03. high`: String,
    val `04. low`: String,
    val `05. price`: String,
    val `06. volume`: String,
    val `07. latest trading day`: String,
    val `08. previous close`: String,
    val `09. change`: String,
    val `10. change percent`: String
)

data class FundOverviewResponse(
    val Symbol: String?,
    val Name: String?,
    val Description: String?,
    val MarketCapitalization: String?,
    val PERatio: String?,
    val PEGRatio: String?,
    val BookValue: String?,
    val DividendPerShare: String?,
    val DividendYield: String?,
    val EPS: String?,
    val RevenuePerShareTTM: String?,
    val ProfitMargin: String?,
    val OperatingMarginTTM: String?,
    val ReturnOnAssetsTTM: String?,
    val ReturnOnEquityTTM: String?,
    val RevenueTTM: String?,
    val GrossProfitTTM: String?,
    val DilutedEPSTTM: String?,
    val QuarterlyEarningsGrowthYOY: String?,
    val QuarterlyRevenueGrowthYOY: String?,
    val AnalystTargetPrice: String?,
    val TrailingPE: String?,
    val ForwardPE: String?,
    val PriceToSalesRatioTTM: String?,
    val PriceToBookRatio: String?,
    val EVToRevenue: String?,
    val EVToEBITDA: String?,
    val Beta: String?,
    val `52WeekHigh`: String?,
    val `52WeekLow`: String?,
    val `50DayMovingAverage`: String?,
    val `200DayMovingAverage`: String?,
    val SharesOutstanding: String?,
    val DividendDate: String?,
    val ExDividendDate: String?
)