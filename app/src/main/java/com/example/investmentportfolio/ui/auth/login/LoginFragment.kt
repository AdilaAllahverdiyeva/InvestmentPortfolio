package com.example.investmentportfolio.ui.auth.login

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.viewpager2.widget.ViewPager2
import com.example.investmentportfolio.R
import com.example.investmentportfolio.databinding.FragmentLoginBinding
import com.example.investmentportfolio.ui.language.LanguageBottomSheetFragment
import com.example.investmentportfolio.ui.auth.otp.OtpDialogFragment
import com.google.android.material.tabs.TabLayoutMediator
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.activityViewModel

class LoginFragment : Fragment(R.layout.fragment_login) {

    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!

    private val viewModel: LoginViewModel by activityViewModel()

    private lateinit var pagerAdapter: LoginPagerAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        _binding = FragmentLoginBinding.bind(view)

        initClicks()
        observeLoginButton()
        setupViewPager()
        setupViewPagerListener()
    }

    private fun initClicks() {

        binding.languageImgBtn.setOnClickListener {
            LanguageBottomSheetFragment().show(parentFragmentManager, "language")
        }

        binding.loginBtn.setOnClickListener {
            OtpDialogFragment().show(parentFragmentManager, "otp")
        }

    }

    private fun observeLoginButton() {

        viewLifecycleOwner.lifecycleScope.launch {

            repeatOnLifecycle(Lifecycle.State.STARTED) {

                viewModel.isLoginEnabled.collect { enabled ->
                    updateLoginButton(enabled)
                }

            }
        }
    }

    private fun updateLoginButton(enabled: Boolean) {

        binding.loginBtn.isEnabled = enabled
        binding.loginBtn.alpha = if (enabled) 1f else 0.5f
    }

    private fun setupViewPager() {

        pagerAdapter = LoginPagerAdapter(this)

        binding.viewPager.adapter = pagerAdapter

        TabLayoutMediator(
            binding.tabLayout,
            binding.viewPager
        ) { tab, position ->

            when (position) {

                0 -> tab.text = getString(R.string.customer_number)

                1 -> tab.text = getString(R.string.asan_imza)
            }

        }.attach()
    }

    private fun setupViewPagerListener() {

        binding.viewPager.registerOnPageChangeCallback(
            object : ViewPager2.OnPageChangeCallback() {

                override fun onPageSelected(position: Int) {
                    viewModel.updateSelectedPage(position)
                }
            }
        )

        viewModel.updateSelectedPage(binding.viewPager.currentItem)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}