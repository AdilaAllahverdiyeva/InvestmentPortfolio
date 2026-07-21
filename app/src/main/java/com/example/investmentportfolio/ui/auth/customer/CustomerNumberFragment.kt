package com.example.investmentportfolio.ui.auth.customer

import android.os.Bundle
import android.view.View
import androidx.core.widget.doAfterTextChanged
import androidx.fragment.app.Fragment
import com.example.investmentportfolio.R
import com.example.investmentportfolio.databinding.FragmentCustomerNumberBinding
import com.example.investmentportfolio.ui.auth.login.LoginViewModel
import org.koin.androidx.viewmodel.ext.android.activityViewModel

class CustomerNumberFragment : Fragment(R.layout.fragment_customer_number) {

    private var _binding: FragmentCustomerNumberBinding? = null
    private val binding get() = _binding!!

    private val viewModel: LoginViewModel by activityViewModel()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        _binding = FragmentCustomerNumberBinding.bind(view)

        setupTextWatchers()
        checkFields()
    }

    private fun setupTextWatchers() {

        binding.customerNumberEdittext.doAfterTextChanged {
            checkFields()
        }

        binding.passwordEditText.doAfterTextChanged {
            checkFields()
        }

        binding.pinEditText.doAfterTextChanged {
            checkFields()
        }
    }

    private fun checkFields() {

        val customerNumber =
            binding.customerNumberEdittext.text.toString().trim()

        val password =
            binding.passwordEditText.text.toString().trim()

        val pin =
            binding.pinEditText.text.toString().trim()

        val isValid =
            customerNumber.isNotBlank() &&
                    password.isNotBlank() &&
                    pin.isNotBlank()

        viewModel.updateCustomerValid(isValid)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}