package com.example.investmentportfolio.ui.auth.otp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import androidx.fragment.app.DialogFragment
import androidx.navigation.fragment.findNavController
import com.example.investmentportfolio.R
import com.example.investmentportfolio.databinding.FragmentOtpDialogBinding

class OtpDialogFragment : DialogFragment() {

    private var _binding: FragmentOtpDialogBinding? = null
    private val binding get() = _binding!!

    companion object {
        private const val DIALOG_WIDTH_PERCENT = 0.9
        private const val DIM_AMOUNT = 0.8f
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentOtpDialogBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        initClicks()
    }

    private fun initClicks() {

        binding.btnConfirm.setOnClickListener {
            findNavController().navigate(R.id.action_loginFragment_to_homeFragment)
        }

        binding.btnCancel.setOnClickListener {
            dismiss()
        }
    }

    override fun onStart() {
        super.onStart()
        setupDialogWindow()
    }

    private fun setupDialogWindow() {

        dialog?.window?.apply {

            setLayout(
                (resources.displayMetrics.widthPixels * DIALOG_WIDTH_PERCENT).toInt(),
                WindowManager.LayoutParams.WRAP_CONTENT
            )

            setBackgroundDrawableResource(android.R.color.transparent)

            attributes = attributes.apply {
                dimAmount = DIM_AMOUNT
            }

            addFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND)
        }
    }

    override fun getTheme(): Int = R.style.OtpDialogTheme

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}