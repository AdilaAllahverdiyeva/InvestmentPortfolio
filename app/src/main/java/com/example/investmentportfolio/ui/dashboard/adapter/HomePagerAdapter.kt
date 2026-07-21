package com.example.investmentportfolio.ui.dashboard.adapter

import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.investmentportfolio.ui.dashboard.AccountFragment
import com.example.investmentportfolio.ui.dashboard.CardFragment
import com.example.investmentportfolio.ui.dashboard.CreditFragment
import com.example.investmentportfolio.ui.dashboard.DepositFragment

class HomePagerAdapter(
    fragment: Fragment
) : FragmentStateAdapter(fragment) {

    override fun getItemCount(): Int = 4

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> CardFragment()
            1 -> AccountFragment()
            2 -> CreditFragment()
            3 -> DepositFragment()
            else -> CardFragment()
        }
    }
}