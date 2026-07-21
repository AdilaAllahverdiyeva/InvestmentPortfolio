//package com.example.investmentportfolio.ui.overview
//
//import android.os.Bundle
//import android.view.View
//import android.widget.ImageView
//import android.widget.TextView
//import androidx.fragment.app.Fragment
//import androidx.viewpager2.adapter.FragmentStateAdapter
//import androidx.viewpager2.widget.ViewPager2
//import com.example.investmentportfolio.R
//import com.example.investmentportfolio.data.model.SelectedTab
//import com.example.investmentportfolio.ui.assets.AssetsFragment
//import com.google.android.material.tabs.TabLayout
//import com.google.android.material.tabs.TabLayoutMediator
//
//class OverviewFragment : Fragment(R.layout.fragment_overview) {
//
//    private var isMasked = false
//
//    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
//        super.onViewCreated(view, savedInstanceState)
//
//        val cardLayout = view.findViewById<View>(R.id.includedOverviewCard)
//
//        val tvBalance = cardLayout.findViewById<TextView>(R.id.tvBalance)
//        val tvProfit = cardLayout.findViewById<TextView>(R.id.tvProfit)
//        val ivEye = cardLayout.findViewById<ImageView>(R.id.ivEye)
//
//        val subTabLayout = view.findViewById<TabLayout>(R.id.subTabLayout)
//        val subViewPager = view.findViewById<ViewPager2>(R.id.subViewPager)
//
//        ivEye.setOnClickListener {
//
//            isMasked = !isMasked
//
//            if (isMasked) {
//                tvBalance.text = "••••••"
//                tvProfit.text = "••••••"
//                ivEye.setImageResource(android.R.drawable.ic_secure)
//            } else {
//                tvBalance.text = "15 842.90 $"
//                tvProfit.text = "↗ 23.00 $ (2.00%)"
//                ivEye.setImageResource(R.drawable.ic_eye)
//            }
//
//            parentFragmentManager.setFragmentResult(
//                "mask_key",
//                Bundle().apply {
//                    putBoolean("masked", isMasked)
//                }
//            )
//        }
//
//        subViewPager.adapter = object : FragmentStateAdapter(this) {
//
//            override fun getItemCount() = 2
//
//            override fun createFragment(position: Int): Fragment {
//                return if (position == 0) {
//                    AssetsFragment.Companion.newInstance(SelectedTab.AKTIVLERIM)
//                } else {
//                    AssetsFragment.Companion.newInstance(SelectedTab.GOZLEYENLER)
//                }
//            }
//        }
//
//        TabLayoutMediator(subTabLayout, subViewPager) { tab, position ->
//            tab.text = if (position == 0) {
//                "Aktivlərim"
//            } else {
//                "Gözləyənlər"
//            }
//        }.attach()
//
//    }
//}