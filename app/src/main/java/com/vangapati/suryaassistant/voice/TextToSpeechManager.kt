package com.vangapati.suryaassistant.voice

import android.content.Context
import android.speech.tts.TextToSpeech
import java.util.Locale

class TextToSpeechManager(context: Context) {

    private var tts: TextToSpeech

    init {

        tts = TextToSpeech(context) { status ->

            if (status == TextToSpeech.SUCCESS) {

                tts.language = Locale.US

            }

        }

    }

    fun speak(text: String) {

        tts.speak(
            text,
            TextToSpeech.QUEUE_FLUSH,
            null,
            null
        )

    }

    fun stop() {

        tts.stop()
        tts.shutdown()

    }

}