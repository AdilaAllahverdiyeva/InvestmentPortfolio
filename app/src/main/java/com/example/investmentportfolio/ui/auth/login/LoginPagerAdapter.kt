package com.example.investmentportfolio.ui.auth.login

import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.investmentportfolio.ui.auth.asan.AsanImzaFragment
import com.example.investmentportfolio.ui.auth.customer.CustomerNumberFragment

class LoginPagerAdapter(fragment: Fragment) : FragmentStateAdapter(fragment) {

    override fun getItemCount(): Int = 2

    override fun createFragment(position: Int): Fragment {

        return when (position) {
            0 -> CustomerNumberFragment()
            1 -> AsanImzaFragment()
            else -> CustomerNumberFragment()
        }
    }
}