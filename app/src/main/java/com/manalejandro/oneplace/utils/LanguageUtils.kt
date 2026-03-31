package com.manalejandro.oneplace.utils

import android.content.Context
import android.content.res.Configuration
import java.util.Locale

object LanguageUtils {

    fun applyLocale(context: Context, langCode: String): Context {
        val locale = when (langCode) {
            "es" -> Locale.forLanguageTag("es")
            "zh" -> Locale.SIMPLIFIED_CHINESE
            else -> Locale.ENGLISH
        }
        Locale.setDefault(locale)
        val config = Configuration(context.resources.configuration)
        config.setLocale(locale)
        return context.createConfigurationContext(config)
    }

    fun displayName(code: String) = when (code) {
        "es" -> "Español"
        "zh" -> "中文"
        else -> "English"
    }
}


