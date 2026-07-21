package com.example.investmentportfolio.ui.dashboard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.CompositePageTransformer
import androidx.viewpager2.widget.MarginPageTransformer
import com.example.investmentportfolio.CardViewModel
import com.example.investmentportfolio.R
import com.example.investmentportfolio.data.model.ActionModel
import com.example.investmentportfolio.data.model.CardModel
import com.example.investmentportfolio.data.model.TransactionModel
import com.example.investmentportfolio.databinding.FragmentCardBinding
import com.example.investmentportfolio.ui.dashboard.adapter.ActionAdapter
import com.example.investmentportfolio.ui.dashboard.adapter.CardSliderAdapter
import com.example.investmentportfolio.ui.dashboard.adapter.TransactionAdapter
import org.koin.androidx.viewmodel.ext.android.viewModel

class CardFragment : Fragment() {

    private var _binding: FragmentCardBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: CardSliderAdapter
    private val viewModel: CardViewModel by viewModel()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentCardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = CardSliderAdapter()

        binding.cardViewPager.adapter = adapter

        binding.recyclerActions.layoutManager =
            GridLayoutManager(requireContext(), 3)



        binding.recyclerTransactions.adapter =
            TransactionAdapter(getTransactions)

        binding.recyclerActions.adapter = ActionAdapter(getActions)

        adapter.submitList(

            listOf(

                CardModel("890.00","Visa Kartmane","****2345"),

                CardModel("1200.00", "MasterCard", "****1234"),

                CardModel("540.00","Visa Gold","****9876")

            )

        )

        binding.cardViewPager.offscreenPageLimit = 3

        binding.cardViewPager.clipChildren = false

        binding.cardViewPager.clipToPadding = false

        (binding.cardViewPager.getChildAt(0) as RecyclerView).apply {
            clipChildren = false
            clipToPadding = false
            setPadding(80,0,80,0)
            overScrollMode = RecyclerView.OVER_SCROLL_NEVER

        }
        val transformer = CompositePageTransformer()

        transformer.addTransformer(
            MarginPageTransformer(40)
        )

        transformer.addTransformer { page, position ->

            val scale = 0.9f + (1 - kotlin.math.abs(position)) * 0.1f

            page.scaleY = scale

            page.alpha = 0.7f + (1 - kotlin.math.abs(position)) * 0.3f

        }

        binding.cardViewPager.setPageTransformer(transformer)
        binding.dots.setViewPager2(binding.cardViewPager)
    }


    private val getActions = listOf(

        ActionModel(
            R.drawable.ic_arrow_right,
            "To Card"
        ),

        ActionModel(
            R.drawable.ic_topup,
            "Top Up"
        ),

        ActionModel(
            R.drawable.ic_payment,
            "Payment"
        )

    )

    private val getTransactions = listOf(

        TransactionModel(
            R.drawable.ic_azercell,
            "Azercell",
            "+99451 999776",
            "10.00₼",
            true
        ),

        TransactionModel(
            R.drawable.ic_azercell,
            "Azercell",
            "+99451 999776",
            "10.00₼",
            true
        ),

        TransactionModel(
            R.drawable.ic_azercell,
            "Internet",
            "KATV, Ailenet, CityNet...",
            "10.00₼",
            false
        ))

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}