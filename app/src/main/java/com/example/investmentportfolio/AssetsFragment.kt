package com.example.investmentportfolio

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.LinearLayout
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class AssetsFragment : Fragment(R.layout.fragment_assets) {

    private lateinit var stockAdapter: StockAdapter
    private lateinit var recyclerView: RecyclerView
    private lateinit var emptyState: LinearLayout

    private var currentTab = SelectedTab.AKTIVLERIM

    companion object {

        private const val ARG_TAB = "arg_tab"

        fun newInstance(tab: SelectedTab): AssetsFragment {
            return AssetsFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_TAB, tab.name)
                }
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        arguments?.getString(ARG_TAB)?.let {
            currentTab = SelectedTab.valueOf(it)
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        recyclerView = view.findViewById(R.id.rvAssets)
        emptyState = view.findViewById(R.id.layoutEmptyState)

        stockAdapter = StockAdapter()

        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = stockAdapter

        parentFragmentManager.setFragmentResultListener(
            "mask_key",
            viewLifecycleOwner
        ) { _, bundle ->

            stockAdapter.setMasked(bundle.getBoolean("masked"))
        }

        loadData()
    }

    private fun loadData() {

        val data =
            if (currentTab == SelectedTab.AKTIVLERIM) {

                listOf(
                    StockItem(
                        "1",
                        R.drawable.img_apple_logo,
                        "Apple Inc",
                        "12.25 AAPL · 211.21 $",
                        "2 587,32 $",
                        "12.20 $ (15.21%)",
                        true
                    ),
                    StockItem(
                        "2",
                        R.drawable.img_apple_logo,
                        "Microsoft Corp",
                        "5.00 MSFT · 420.10 $",
                        "2 100,50 $",
                        "45.10 $ (2.19%)",
                        true
                    ),
                    StockItem(
                        "3",
                        R.drawable.img_nvidia_logo,
                        "NVIDIA",
                        "8.50 NVDA · 170.00 $",
                        "1 445,00 $",
                        "30.00 $ (2.12%)",
                        true
                    ),
                    StockItem(
                        "4",
                        R.drawable.img_nvidia_logo,
                        "Apple Inc",
                        "12.25 AAPL · 211.21 $",
                        "2 587,32 $",
                        "12.20 $ (15.21%)",
                        true
                    ),
                    StockItem(
                        "5",
                        R.drawable.img_apple_logo,
                        "Microsoft Corp",
                        "5.00 MSFT · 420.10 $",
                        "2 100,50 $",
                        "45.10 $ (2.19%)",
                        true
                    ),
                    StockItem(
                        "6",
                        R.drawable.img_apple_logo,
                        "Apple Inc",
                        "12.25 AAPL · 211.21 $",
                        "2 587,32 $",
                        "12.20 $ (15.21%)",
                        true
                    ),
                    StockItem(
                        "7",
                        R.drawable.img_nvidia_logo,
                        "Microsoft Corp",
                        "5.00 MSFT · 420.10 $",
                        "2 100,50 $",
                        "45.10 $ (2.19%)",
                        true
                    ),
                    StockItem(
                        "8",
                        R.drawable.img_nvidia_logo,
                        "Apple Inc",
                        "12.25 AAPL · 211.21 $",
                        "2 587,32 $",
                        "12.20 $ (15.21%)",
                        true
                    ),
                    StockItem(
                        "9",
                        R.drawable.img_apple_logo,
                        "Microsoft Corp",
                        "5.00 MSFT · 420.10 $",
                        "2 100,50 $",
                        "45.10 $ (2.19%)",
                        true
                    ),
                    StockItem(
                        "10",
                        R.drawable.img_apple_logo,
                        "Apple Inc",
                        "12.25 AAPL · 211.21 $",
                        "2 587,32 $",
                        "12.20 $ (15.21%)",
                        true
                    )
                )

            } else {

                emptyList()

            }

        if (data.isEmpty()) {

            recyclerView.visibility = View.GONE
            emptyState.visibility = View.VISIBLE

        } else {

            recyclerView.visibility = View.VISIBLE
            emptyState.visibility = View.GONE

            stockAdapter.submitList(data)
        }
    }
}