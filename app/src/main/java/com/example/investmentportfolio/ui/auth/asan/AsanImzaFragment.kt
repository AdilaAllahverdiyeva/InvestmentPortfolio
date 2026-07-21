package com.example.investmentportfolio.ui.auth.asan

import android.os.Bundle
import android.view.View
import androidx.core.widget.doAfterTextChanged
import androidx.fragment.app.Fragment
import com.example.investmentportfolio.R
import com.example.investmentportfolio.databinding.FragmentAsanImzaBinding
import com.example.investmentportfolio.ui.auth.login.LoginViewModel
import org.koin.androidx.viewmodel.ext.android.activityViewModel

class AsanImzaFragment : Fragment(R.layout.fragment_asan_imza) {

    private var _binding: FragmentAsanImzaBinding? = null
    private val binding get() = _binding!!

    private val viewModel: LoginViewModel by activityViewModel()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        _binding = FragmentAsanImzaBinding.bind(view)

        setupTextWatchers()
        checkFields()
    }

    private fun setupTextWatchers() {

        binding.customerPhoneEdittext.doAfterTextChanged {
            checkFields()
        }

        binding.passwordEditText.doAfterTextChanged {
            checkFields()
        }
    }

    private fun checkFields() {

        val phone = binding.customerPhoneEdittext.text.toString().trim()
        val password = binding.passwordEditText.text.toString().trim()

        val isValid = phone.isNotBlank() && password.isNotBlank()

        viewModel.updateAsanValid(isValid)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}