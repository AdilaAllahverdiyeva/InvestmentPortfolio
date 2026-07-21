//package com.example.investmentportfolio.more.adapter
//
//import androidx.fragment.app.Fragment
//import androidx.viewpager2.adapter.FragmentStateAdapter
//import com.example.investmentportfolio.ui.operations.OperationsFragment
//import com.example.investmentportfolio.ui.overview.OverviewFragment
//
//class PortfolioPagerAdapter(fragment: Fragment) : FragmentStateAdapter(fragment) {
//    override fun getItemCount(): Int = 2
//
//    override fun createFragment(position: Int): Fragment {
//        return when (position) {
//            0 -> OverviewFragment()
//            1 -> OperationsFragment()
//            else -> OverviewFragment()
//        }
//    }
//}

//adapterlerde viewholderleri ayir
//overscrollmode never
//olculeri duzelt
//supporta bax
//koin istifade et dependency extension olaraq son versiya lmasa 3.1.4 yoxla
//concatadaptere bax
//listadapterle recyclerviewadapter arasdir