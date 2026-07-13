package com.example.investmentportfolio

import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter

class SubAssetsPagerAdapter(fragment: Fragment) : FragmentStateAdapter(fragment) {
    override fun getItemCount(): Int = 2

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> AssetsFragment.newInstance(SelectedTab.AKTIVLERIM)
            else -> AssetsFragment.newInstance(SelectedTab.GOZLEYENLER)
        }
    }
}