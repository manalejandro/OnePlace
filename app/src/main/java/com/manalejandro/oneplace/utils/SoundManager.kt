package com.manalejandro.oneplace.utils

import android.media.AudioManager
import android.media.ToneGenerator

object SoundManager {

    private val toneGen by lazy {
        ToneGenerator(AudioManager.STREAM_NOTIFICATION, 100)
    }

    /** Played when a location is saved successfully */
    fun playSaveSound() {
        runCatching { toneGen.startTone(ToneGenerator.TONE_PROP_BEEP, 350) }
    }

    /** Played when the user navigates to a saved location */
    fun playNavigateSound() {
        runCatching { toneGen.startTone(ToneGenerator.TONE_CDMA_ALERT_CALL_GUARD, 600) }
    }
}

