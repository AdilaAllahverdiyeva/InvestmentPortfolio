package com.example.investmentportfolio.ui.dashboard

import androidx.recyclerview.widget.DiffUtil
import com.example.investmentportfolio.data.model.CardModel

class CardDiffUtil : DiffUtil.ItemCallback<CardModel>() {

    override fun areItemsTheSame(
        oldItem: CardModel,
        newItem: CardModel
    ): Boolean {
        return oldItem.cardNumber == newItem.cardNumber
    }

    override fun areContentsTheSame(
        oldItem: CardModel,
        newItem: CardModel
    ): Boolean {
        return oldItem == newItem
    }
}