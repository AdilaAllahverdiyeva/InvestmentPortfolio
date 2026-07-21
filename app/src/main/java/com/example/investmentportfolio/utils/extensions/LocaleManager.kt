package com.example.investmentportfolio.utils.extensions

import android.content.Context
import android.content.res.Configuration
import java.util.Locale

object LocaleManager {

    private const val PREF_NAME = "language_pref"
    private const val KEY_LANGUAGE = "language"

    fun setLocale(context: Context, language: String) {

        val preferences = context.getSharedPreferences(
            PREF_NAME,
            Context.MODE_PRIVATE
        )

        preferences.edit()
            .putString(KEY_LANGUAGE, language)
            .apply()

        val locale = Locale(language)

        Locale.setDefault(locale)

        val configuration = Configuration(context.resources.configuration)
        configuration.setLocale(locale)

        context.resources.updateConfiguration(
            configuration,
            context.resources.displayMetrics
        )
    }

    fun getLanguage(context: Context): String {

        val preferences = context.getSharedPreferences(
            PREF_NAME,
            Context.MODE_PRIVATE
        )

        return preferences.getString(KEY_LANGUAGE, "az") ?: "az"
    }
}