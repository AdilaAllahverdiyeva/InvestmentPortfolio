package com.example.investmentportfolio.ui.dashboard.viewholder

import androidx.recyclerview.widget.RecyclerView
import com.example.investmentportfolio.data.model.CardModel
import com.example.investmentportfolio.databinding.ItemCardBinding

class CardViewHolder(
    val binding: ItemCardBinding
) : RecyclerView.ViewHolder(binding.root) {

    fun bind(item: CardModel) {

        binding.amounttv.text = item.amount
        binding.cardNametv.text = item.cardName
        binding.cardNumberTv.text = item.cardNumber

    }
}