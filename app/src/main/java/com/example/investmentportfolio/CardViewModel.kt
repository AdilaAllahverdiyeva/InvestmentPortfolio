package com.example.investmentportfolio

import androidx.lifecycle.ViewModel
import com.example.investmentportfolio.data.model.CardModel

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class CardViewModel : ViewModel() {

    private val allItems = listOf(

        CardModel(
            "Visa Kartım",
            "890.00 ₼",
            "****2345"
        ),

        CardModel(
            "Master Kart",
            "250.00 ₼",
            "****9876"
        ),

        CardModel(
            "Cari Hesab",
            "1500.00 ₼",
            "AZ12XXXX"
        ),

        CardModel(
            "Əmanət",
            "7000.00 ₼",
            "12 ay"
        ),

        CardModel(
            "İstehlak Krediti",
            "4300 ₼",
            "Aylıq 210 ₼"
        )
    )
}