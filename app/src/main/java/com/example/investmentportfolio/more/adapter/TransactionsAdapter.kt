//package com.example.investmentportfolio.more.adapter
//
//import android.view.LayoutInflater
//import android.view.View
//import android.view.ViewGroup
//import android.widget.ImageView
//import android.widget.TextView
//import androidx.core.content.ContextCompat
//import androidx.recyclerview.widget.DiffUtil
//import androidx.recyclerview.widget.ListAdapter
//import androidx.recyclerview.widget.RecyclerView
//import com.example.investmentportfolio.R
//import com.example.investmentportfolio.data.model.TransactionItem
//import com.example.investmentportfolio.data.model.TransactionType
//
//class TransactionsAdapter :
//    ListAdapter<TransactionItem, TransactionsAdapter.TransactionViewHolder>(TransactionDiffCallback()) {
//
//    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TransactionViewHolder {
//        val view = LayoutInflater.from(parent.context)
//            .inflate(R.layout.item_transaction_row, parent, false)
//        return TransactionViewHolder(view)
//    }
//
//    override fun onBindViewHolder(holder: TransactionViewHolder, position: Int) {
//        holder.bind(getItem(position))
//    }
//
//    class TransactionViewHolder(view: View) : RecyclerView.ViewHolder(view) {
//        private val logo: ImageView = view.findViewById(R.id.ivCompanyLogo)
//        private val name: TextView = view.findViewById(R.id.tvCompanyName)
//        private val type: TextView = view.findViewById(R.id.tvTransactionType)
//        private val details: TextView = view.findViewById(R.id.tvAssetDetails)
//        private val amount: TextView = view.findViewById(R.id.tvAmount)
//        private val date: TextView = view.findViewById(R.id.tvDateTime)
//
//        fun bind(item: TransactionItem) {
//            name.text = item.companyName
//            details.text = "· ${item.assetDetails}"
//            amount.text = item.amount
//            date.text = item.dateTime
//            logo.setImageResource(item.logo)
//
//            when (item.type) {
//                TransactionType.ALIS -> {
//                    type.text = "Alış"
//                    type.setTextColor(
//                        ContextCompat.getColor(
//                            itemView.context,
//                            R.color.investmentportfolio_color_positive
//                        )
//                    )
//                }
//
//                TransactionType.SATIS -> {
//                    type.text = "Satış"
//                    type.setTextColor(
//                        ContextCompat.getColor(
//                            itemView.context,
//                            R.color.investmentportfolio_color_warning
//                        )
//                    )
//                }
//
//                TransactionType.LEGV -> {
//                    type.text = "Ləğv"
//                    type.setTextColor(
//                        ContextCompat.getColor(
//                            itemView.context,
//                            R.color.investmentportfolio_color_negative
//                        )
//                    )
//                }
//            }
//        }
//    }
//}
//
//class TransactionDiffCallback : DiffUtil.ItemCallback<TransactionItem>() {
//    override fun areItemsTheSame(oldItem: TransactionItem, newItem: TransactionItem): Boolean =
//        oldItem.id == newItem.id
//
//    override fun areContentsTheSame(oldItem: TransactionItem, newItem: TransactionItem): Boolean =
//        oldItem == newItem
//}