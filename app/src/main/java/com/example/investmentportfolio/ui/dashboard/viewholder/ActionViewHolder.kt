package com.example.investmentportfolio.ui.dashboard.viewholder

import androidx.recyclerview.widget.RecyclerView
import com.example.investmentportfolio.data.model.ActionModel
import com.example.investmentportfolio.databinding.ItemActionBinding

class ActionViewHolder(
   private val binding: ItemActionBinding
) : RecyclerView.ViewHolder(binding.root) {

   fun bind(item: ActionModel) {

       binding.actionBtn.setImageResource(item.icon)
       binding.actionTv.text = item.title
   }
}