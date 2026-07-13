package com.example.investmentportfolio

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.widget.PopupMenu
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.datepicker.MaterialDatePicker
import com.google.android.material.imageview.ShapeableImageView
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class OperationsFragment : Fragment(R.layout.fragment_operations) {

    private lateinit var transactionAdapter: TransactionAdapter

    private var allTransactions = listOf<TransactionItem>()

    private var startDateMillis: Long? = null
    private var endDateMillis: Long? = null

    private var selectedType = "Hamısı"

    private val displayFormatter =
        SimpleDateFormat("dd.MM.yyyy", Locale.getDefault())

    private val transactionFormatter =
        SimpleDateFormat("dd.MM.yyyy, HH:mm", Locale.getDefault())

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnStartDate = view.findViewById<TextView>(R.id.btnStartDate)
        val btnEndDate = view.findViewById<TextView>(R.id.btnEndDate)
        val btnFilterType = view.findViewById<TextView>(R.id.btnFilterType)
        val rvTransactions = view.findViewById<RecyclerView>(R.id.rvTransactions)

        transactionAdapter = TransactionAdapter()

        rvTransactions.layoutManager = LinearLayoutManager(requireContext())
        rvTransactions.adapter = transactionAdapter

        allTransactions = getMockData()
        transactionAdapter.setData(allTransactions)

        btnStartDate.setOnClickListener {

            val picker = MaterialDatePicker.Builder.datePicker()
                .setTitleText("Başlanğıc Tarixi")
                .build()

            picker.addOnPositiveButtonClickListener { selection ->

                startDateMillis = selection

                btnStartDate.text =
                    "${displayFormatter.format(Date(selection))} ▼"

                applyFilters()
            }

            picker.show(parentFragmentManager, "START_DATE")
        }

        btnEndDate.setOnClickListener {

            val picker = MaterialDatePicker.Builder.datePicker()
                .setTitleText("Son Tarixi")
                .build()

            picker.addOnPositiveButtonClickListener { selection ->

                endDateMillis = selection

                btnEndDate.text =
                    "${displayFormatter.format(Date(selection))} ▼"

                applyFilters()
            }

            picker.show(parentFragmentManager, "END_DATE")
        }

        btnFilterType.setOnClickListener {

            val popup = PopupMenu(requireContext(), btnFilterType)

            popup.menu.add("Hamısı")
            popup.menu.add("Alış")
            popup.menu.add("Satış")
            popup.menu.add("Ləğv")

            popup.setOnMenuItemClickListener {

                selectedType = it.title.toString()

                btnFilterType.text = "$selectedType ▼"

                applyFilters()

                true
            }

            popup.show()
        }
    }

    private fun applyFilters() {

        val filteredList = allTransactions.filter { item ->

            val itemTime =
                transactionFormatter.parse(item.dateTime)?.time ?: 0L

            val typeMatches = when (selectedType) {

                "Hamısı" -> true

                "Alış" -> item.type == TransactionType.ALIS

                "Satış" -> item.type == TransactionType.SATIS

                "Ləğv" -> item.type == TransactionType.LEGV

                else -> true
            }

            val startMatches =
                startDateMillis == null || itemTime >= startDateMillis!!

            val endMatches =
                endDateMillis == null || itemTime <= endDateMillis!! + 86_399_999

            typeMatches && startMatches && endMatches
        }

        transactionAdapter.setData(filteredList)
    }

    private fun getMockData() = listOf(

        TransactionItem(
            "1",
            R.drawable.img_apple_logo,
            "Apple Inc",
            TransactionType.ALIS,
            "0.006 AAPL",
            "0.80 $",
            "11.02.2025, 18:30"
        ),

        TransactionItem(
            "2",
            R.drawable.img_nvidia_logo,
            "Microsoft Corp",
            TransactionType.SATIS,
            "0.15 MSFT",
            "5.00 $",
            "11.03.2025, 14:45"
        ),

        TransactionItem(
            "3",
            R.drawable.img_apple_logo,
            "NVIDIA",
            TransactionType.LEGV,
            "0.15 NVDA",
            "0.30 $",
            "11.07.2025, 09:15"
        ),
        TransactionItem(
            "4",
            R.drawable.img_apple_logo,
            "Apple Inc",
            TransactionType.ALIS,
            "0.006 AAPL",
            "0.80 $",
            "11.08.2025, 18:30"
        ),

        TransactionItem(
            "5",
            R.drawable.img_nvidia_logo,
            "Microsoft Corp",
            TransactionType.SATIS,
            "0.15 MSFT",
            "5.00 $",
            "11.09.2025, 14:45"
        ),

        TransactionItem(
            "6",
            R.drawable.img_apple_logo,
            "NVIDIA",
            TransactionType.LEGV,
            "0.15 NVDA",
            "0.30 $",
            "11.10.2025, 09:15"
        )
    )
}



class TransactionAdapter : RecyclerView.Adapter<TransactionAdapter.ViewHolder>() {

    private var list = listOf<TransactionItem>()

    fun setData(newList: List<TransactionItem>) {
        list = newList
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_transaction_row, parent, false)

        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(list[position])
    }

    override fun getItemCount() = list.size

    class ViewHolder(v: View) : RecyclerView.ViewHolder(v) {

        private val name = v.findViewById<TextView>(R.id.tvCompanyName)
        private val type = v.findViewById<TextView>(R.id.tvTransactionType)
        private val details = v.findViewById<TextView>(R.id.tvAssetDetails)
        private val amount = v.findViewById<TextView>(R.id.tvAmount)
        private val date = v.findViewById<TextView>(R.id.tvDateTime)
        private val logo = v.findViewById<ShapeableImageView>(R.id.ivCompanyLogo)

        fun bind(item: TransactionItem) {

            name.text = item.companyName
            details.text = "· ${item.assetDetails}"
            amount.text = item.amount
            date.text = item.dateTime
            logo.setImageResource(item.logo)

            when (item.type) {

                TransactionType.ALIS -> {
                    type.text = "Alış"
                    type.setTextColor(Color.parseColor("#4CAF50"))
                }

                TransactionType.SATIS  -> {
                    type.text = "Satış"
                    type.setTextColor(Color.parseColor("#FF9800"))
                }

                TransactionType.LEGV -> {
                    type.text = "Ləğv"
                    type.setTextColor(Color.RED)
                }
            }
        }
    }
}