package com.example.workoutgenerator

import android.content.Context
import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.core.os.LocaleListCompat

object LocaleManager {
    var currentLanguage by mutableStateOf(resolveLanguage())
        private set

    fun applySavedLanguage() {
        val language = resolveLanguage()
        AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags(language))
        currentLanguage = language
    }

    fun toggleLanguage(context: Context) {
        val next = if (currentLanguage == "hu") "en" else "hu"
        AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags(next))
        currentLanguage = next
        context.findActivity()?.recreate()
    }

    private fun resolveLanguage(): String {
        val locales = AppCompatDelegate.getApplicationLocales()
        val tag = locales[0]?.language ?: java.util.Locale.getDefault().language
        return if (tag == "hu") "hu" else "en"
    }
}
