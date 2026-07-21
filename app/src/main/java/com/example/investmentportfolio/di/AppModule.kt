package com.example.investmentportfolio.di

import com.example.investmentportfolio.CardViewModel
import com.example.investmentportfolio.HomeViewModel
import com.example.investmentportfolio.ui.auth.login.LoginViewModel
import com.example.investmentportfolio.ui.dashboard.adapter.HomePagerAdapter
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {

    viewModel {
        HomeViewModel()
    }


    viewModel {
        CardViewModel()
    }

}