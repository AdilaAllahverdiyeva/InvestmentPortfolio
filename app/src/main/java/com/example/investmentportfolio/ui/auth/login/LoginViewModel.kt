package com.example.investmentportfolio.ui.auth.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn


class LoginViewModel : ViewModel() {

    private val _customerValid = MutableStateFlow(false)
    private val _asanValid = MutableStateFlow(false)
    private val _selectedPage = MutableStateFlow(0)

    val isLoginEnabled: StateFlow<Boolean> =
        combine(
            _customerValid,
            _asanValid,
            _selectedPage
        ) { customerValid, asanValid, page ->

            when (page) {
                0 -> customerValid
                1 -> asanValid
                else -> false
            }

        }.stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            false
        )

    fun updateCustomerValid(isValid: Boolean) {
        _customerValid.value = isValid
    }

    fun updateAsanValid(isValid: Boolean) {
        _asanValid.value = isValid
    }

    fun updateSelectedPage(page: Int) {
        _selectedPage.value = page
    }
}

//window status bar status bara true olduqda qara reng verir