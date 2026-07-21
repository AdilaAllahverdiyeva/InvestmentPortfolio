//package com.example.investmentportfolio.ui.portfolio
//
//import android.os.Bundle
//import android.view.View
//import androidx.fragment.app.Fragment
//import androidx.viewpager2.adapter.FragmentStateAdapter
//import androidx.viewpager2.widget.ViewPager2
//import com.example.investmentportfolio.R
//import com.example.investmentportfolio.ui.operations.OperationsFragment
//import com.example.investmentportfolio.ui.overview.OverviewFragment
//import com.google.android.material.tabs.TabLayout
//import com.google.android.material.tabs.TabLayoutMediator
//
//class PortfolioFragment : Fragment(R.layout.fragment_portfolio) {
//
//    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
//        super.onViewCreated(view, savedInstanceState)
//
//        val viewPager = view.findViewById<ViewPager2>(R.id.viewPager)
//        val mainTabLayout = view.findViewById<TabLayout>(R.id.mainTabLayout)
//
//        viewPager.adapter = object : FragmentStateAdapter(this) {
//            override fun getItemCount(): Int = 2
//            override fun createFragment(position: Int): Fragment =
//                if (position == 0) OverviewFragment() else OperationsFragment()
//        }
//        viewPager.offscreenPageLimit = 2
//
//        TabLayoutMediator(mainTabLayout, viewPager) { tab, position ->
//            tab.text = if (position == 0) "Ümumi baxış" else "Əməliyyatlar"
//        }.attach()
//    }
//}