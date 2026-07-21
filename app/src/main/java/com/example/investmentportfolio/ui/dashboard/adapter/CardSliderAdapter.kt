package com.example.investmentportfolio.ui.dashboard.adapter

import android.text.Spannable
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.text.style.RelativeSizeSpan
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.ListAdapter
import com.example.investmentportfolio.R
import com.example.investmentportfolio.data.model.CardModel
import com.example.investmentportfolio.databinding.ItemCardBinding
import com.example.investmentportfolio.ui.dashboard.CardDiffUtil
import com.example.investmentportfolio.ui.dashboard.viewholder.CardViewHolder
import com.google.android.material.textview.MaterialTextView

class CardSliderAdapter :
    ListAdapter<CardModel, CardViewHolder>(CardDiffUtil()) {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CardViewHolder {

        val binding = ItemCardBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return CardViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: CardViewHolder,
        position: Int
    ) {
        val card = getItem(position)

        holder.bind(card)

        bindAmount(
            textView = holder.binding.amounttv,
            amount = "890.00₼"
        )
    }

    private fun bindAmount(
        textView: MaterialTextView,
        amount: String
    ) {
        val spannable = SpannableString(amount)

        val decimalStart = amount.indexOf(".")

        if (decimalStart != -1) {

            spannable.setSpan(
                RelativeSizeSpan(0.55f),
                decimalStart,
                amount.length,
                Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
            )

            spannable.setSpan(
                ForegroundColorSpan(
                    ContextCompat.getColor(
                        textView.context,
                        R.color.investmentportfolio_color_secondary_text
                    )
                ),
                decimalStart,
                amount.length,
                Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
            )
        }

        textView.text = spannable
    }
}