package com.example.investmentportfolio.data.model

data class TransactionModel(
    val icon: Int,
    val title: String,
    val subtitle: String,
    val amount: String,
    val isExpense: Boolean
)