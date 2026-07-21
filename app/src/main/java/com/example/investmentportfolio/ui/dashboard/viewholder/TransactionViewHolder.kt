package com.example.investmentportfolio.ui.dashboard.viewholder

import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.investmentportfolio.R
import com.example.investmentportfolio.data.model.TransactionModel
import com.example.investmentportfolio.databinding.ItemTransactionBinding

class TransactionViewHolder(
   private val binding: ItemTransactionBinding
) : RecyclerView.ViewHolder(binding.root) {

   fun bind(item: TransactionModel) {

       binding.imgIcon.setImageResource(item.icon)

       binding.tvTitle.text = item.title

       binding.tvSubtitle.text = item.subtitle

       binding.tvAmount.text = item.amount

       binding.tvAmount.setTextColor(
           ContextCompat.getColor(
               binding.root.context,
               if (item.isExpense)
                   R.color.transaction_expense
               else
                   R.color.transaction_amount_color
           )
       )
   }
}