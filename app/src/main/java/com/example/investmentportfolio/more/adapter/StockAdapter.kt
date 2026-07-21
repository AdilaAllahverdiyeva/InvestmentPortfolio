//package com.example.investmentportfolio.more.adapter
//
//import android.view.LayoutInflater
//import android.view.View
//import android.view.ViewGroup
//import android.widget.TextView
//import androidx.core.content.ContextCompat
//import androidx.recyclerview.widget.DiffUtil
//import androidx.recyclerview.widget.ListAdapter
//import androidx.recyclerview.widget.RecyclerView
//import com.example.investmentportfolio.R
//import com.example.investmentportfolio.data.model.StockItem
//import com.google.android.material.imageview.ShapeableImageView
//
//class StockAdapter : ListAdapter<StockItem, StockAdapter.StockViewHolder>(StockDiffCallback()) {
//
//
//    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StockViewHolder {
//        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_stock, parent, false)
//        return StockViewHolder(view)
//    }
//
//    override fun onBindViewHolder(holder: StockViewHolder, position: Int) {
//        holder.bind(getItem(position))
//    }
//
//    class StockViewHolder(view: View) : RecyclerView.ViewHolder(view) {
//        private val tvCompanyName: TextView = view.findViewById(R.id.tvStockName)
//        private val tvTickerAndPrice: TextView = view.findViewById(R.id.tvStockDetails)
//        private val tvTotalValue: TextView = view.findViewById(R.id.tvStockValue)
//        private val tvProfitText: TextView = view.findViewById(R.id.tvStockProfit)
//        private val ivLogo = view.findViewById<ShapeableImageView>(R.id.ivStockLogo)
//
//        fun bind(item: StockItem) {
//            tvCompanyName.text = item.name
//            tvTickerAndPrice.text = item.details
//
//            ivLogo.setImageResource(item.logo)
//
//            if (false) {
//                tvTotalValue.text = "••••"
//                tvProfitText.text = "••••"
//                tvProfitText.setTextColor(ContextCompat.getColor(itemView.context, R.color.investmentportfolio_color_text_secondary))
//            } else {
//                tvTotalValue.text = item.value
//                tvProfitText.text = item.profit
//
//                val colorRes = if (item.isProfitPositive) {
//                    R.color.investmentportfolio_color_positive
//                } else {
//                    R.color.investmentportfolio_color_negative
//                }
//                tvProfitText.setTextColor(ContextCompat.getColor(itemView.context, colorRes))
//            }
//        }
//    }
//}
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//class StockDiffCallback : DiffUtil.ItemCallback<StockItem>() {
//    override fun areItemsTheSame(oldItem: StockItem, newItem: StockItem): Boolean = oldItem.id == newItem.id
//    override fun areContentsTheSame(oldItem: StockItem, newItem: StockItem): Boolean = oldItem == newItem
//}

//utils icinde olmalidir extension
//viewholderleri ayir
