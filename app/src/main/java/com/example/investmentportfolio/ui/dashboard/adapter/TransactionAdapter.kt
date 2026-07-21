package com.example.investmentportfolio.ui.dashboard.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.investmentportfolio.data.model.TransactionModel
import com.example.investmentportfolio.databinding.ItemTransactionBinding
import com.example.investmentportfolio.ui.dashboard.viewholder.TransactionViewHolder

class TransactionAdapter(
    private val list: List<TransactionModel>
) : RecyclerView.Adapter<TransactionViewHolder>() {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): TransactionViewHolder {

        val binding = ItemTransactionBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return TransactionViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: TransactionViewHolder,
        position: Int
    ) {
        holder.bind(list[position])
    }

    override fun getItemCount() = list.size
}