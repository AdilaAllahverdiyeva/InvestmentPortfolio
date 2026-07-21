package com.example.investmentportfolio.ui.dashboard.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.investmentportfolio.data.model.ActionModel
import com.example.investmentportfolio.databinding.ItemActionBinding
import com.example.investmentportfolio.ui.dashboard.viewholder.ActionViewHolder

class ActionAdapter(
    private val list: List<ActionModel>
) : RecyclerView.Adapter<ActionViewHolder>() {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ActionViewHolder {

        val binding = ItemActionBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return ActionViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ActionViewHolder,
        position: Int
    ) {
        holder.bind(list[position])
    }

    override fun getItemCount(): Int = list.size
}