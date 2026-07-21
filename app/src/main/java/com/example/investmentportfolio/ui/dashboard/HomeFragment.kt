package com.example.investmentportfolio.ui.dashboard

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.investmentportfolio.HomeViewModel
import com.example.investmentportfolio.R
import com.example.investmentportfolio.databinding.FragmentHomeBinding
import com.example.investmentportfolio.ui.dashboard.adapter.HomePagerAdapter
import com.google.android.material.tabs.TabLayoutMediator
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel

class HomeFragment : Fragment(R.layout.fragment_home) {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private val viewModel: HomeViewModel by viewModel()


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        _binding = FragmentHomeBinding.bind(view)


        binding.viewPager.adapter = HomePagerAdapter(this)

        TabLayoutMediator(binding.tabLayout, binding.viewPager) { tab, position ->
            tab.text = when (position) {
                0 -> "Kart"
                1 -> "Hesab"
                2 -> "Kredit"
                3 -> "Əmanət"
                else -> ""
            }
        }.attach()


        observeBanner()

        clickListeners()
    }

    private fun clickListeners() {

        binding.btnUpdate.setOnClickListener {

            viewModel.updateApp()

            Toast.makeText(
                requireContext(),
                "Tətbiq yeniləndi",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    private fun observeBanner() {

        viewLifecycleOwner.lifecycleScope.launch {

            repeatOnLifecycle(Lifecycle.State.STARTED) {

                viewModel.showUpdateBanner.collect { show ->

                    binding.updateBanner.isVisible = show

                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}