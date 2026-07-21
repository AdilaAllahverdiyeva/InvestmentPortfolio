package com.example.investmentportfolio.ui.language

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.investmentportfolio.databinding.FragmentLanguageBottomSheetBinding
import com.example.investmentportfolio.utils.extensions.LocaleManager
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class LanguageBottomSheetFragment : BottomSheetDialogFragment() {

    private var _binding: FragmentLanguageBottomSheetBinding? = null
    private val binding get() = _binding!!

    companion object {
        private const val EXTRA_BOTTOM_MARGIN_DP = 20
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLanguageBottomSheetBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        applyBottomInset()

        initClicks()
        setCurrentLanguage()
    }

    private fun applyBottomInset() {

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { view, insets ->

            val navigationBarHeight =
                insets.getInsets(WindowInsetsCompat.Type.systemBars()).bottom

            val extraMargin =
                (EXTRA_BOTTOM_MARGIN_DP * resources.displayMetrics.density).toInt()

            val params = view.layoutParams as ViewGroup.MarginLayoutParams
            params.bottomMargin = navigationBarHeight + extraMargin
            view.layoutParams = params

            insets
        }
    }

    override fun onStart() {
        super.onStart()

        val bottomSheet = dialog?.findViewById<View>(
            com.google.android.material.R.id.design_bottom_sheet
        ) ?: return

        BottomSheetBehavior.from(bottomSheet).apply {
            state = BottomSheetBehavior.STATE_EXPANDED
            skipCollapsed = true
        }
    }

    private fun initClicks() {

        binding.closeBtn.setOnClickListener {
            dismiss()
        }

        binding.azRb.setOnClickListener {
            changeLanguage("az")
        }

        binding.enRb.setOnClickListener {
            changeLanguage("en")
        }

        binding.ruRb.setOnClickListener {
            changeLanguage("ru")
        }
    }

    private fun changeLanguage(language: String) {

        LocaleManager.setLocale(requireContext(), language)

        dismiss()

        requireActivity().recreate()
    }

    private fun setCurrentLanguage() {

        when (LocaleManager.getLanguage(requireContext())) {
            "az" -> binding.azRb.isChecked = true
            "en" -> binding.enRb.isChecked = true
            "ru" -> binding.ruRb.isChecked = true
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}