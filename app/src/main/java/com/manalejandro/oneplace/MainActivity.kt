package com.manalejandro.oneplace

import android.content.Context
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.manalejandro.oneplace.ui.navigation.AppNavGraph
import com.manalejandro.oneplace.ui.theme.OnePlaceTheme
import com.manalejandro.oneplace.utils.LanguageUtils
import com.manalejandro.oneplace.utils.PreferencesManager

class MainActivity : AppCompatActivity() {

    override fun attachBaseContext(newBase: Context) {
        val lang = PreferencesManager.getLanguage(newBase)
        super.attachBaseContext(LanguageUtils.applyLocale(newBase, lang))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OnePlaceTheme {
                AppNavGraph(
                    onRestartActivity = { recreate() },
                    onExitApp = { finishAffinity() }
                )
            }
        }
    }
}

