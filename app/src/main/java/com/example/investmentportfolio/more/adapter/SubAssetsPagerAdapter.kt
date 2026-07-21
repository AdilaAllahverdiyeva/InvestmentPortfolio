//package com.example.investmentportfolio.more.adapter
//
//import androidx.fragment.app.Fragment
//import androidx.viewpager2.adapter.FragmentStateAdapter
//import com.example.investmentportfolio.data.model.SelectedTab
//import com.example.investmentportfolio.ui.assets.AssetsFragment
//
//class SubAssetsPagerAdapter(fragment: Fragment) : FragmentStateAdapter(fragment) {
//    override fun getItemCount(): Int = 2
//
//    override fun createFragment(position: Int): Fragment {
//        return when (position) {
//            0 -> AssetsFragment.Companion.newInstance(SelectedTab.AKTIVLERIM)
//            else -> AssetsFragment.Companion.newInstance(SelectedTab.GOZLEYENLER)
//        }
//    }
//}
//
////layoutmanageri xmlde ver