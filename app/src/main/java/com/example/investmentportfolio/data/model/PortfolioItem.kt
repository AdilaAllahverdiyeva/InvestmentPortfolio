package com.example.investmentportfolio.data.model

data class StockItem(
    val id: String,
    val logo: Int,
    val name: String,
    val details: String,
    val value: String,
    val profit: String,
    val isProfitPositive: Boolean = true
)

data class TransactionItem(
    val id: String,
    val logo: Int,
    val companyName: String,
    val type: TransactionType,
    val assetDetails: String,
    val amount: String,
    val dateTime: String

)

enum class SelectedTab { AKTIVLERIM, GOZLEYENLER }
enum class TransactionType { ALIS, SATIS, LEGV }