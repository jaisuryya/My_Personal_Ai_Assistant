package com.vangapati.suryaassistant

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.remember
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.vangapati.suryaassistant.assistant.AssistantBrain
import com.vangapati.suryaassistant.assistant.HomeScreen
import com.vangapati.suryaassistant.controller.PhoneController
import com.vangapati.suryaassistant.manager.AppManager
import com.vangapati.suryaassistant.ui.theme.SuryaAssistantTheme
import com.vangapati.suryaassistant.voice.SpeechRecognitionManager
import com.vangapati.suryaassistant.voice.TextToSpeechManager

class MainActivity : ComponentActivity() {

    companion object {
        private const val RECORD_AUDIO_PERMISSION = 100
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        requestMicrophonePermission()

        setContent {

            val tts = remember {
                TextToSpeechManager(this)
            }

            val appManager = remember {
                AppManager(this).apply {
                    loadInstalledApps()
                }
            }

            val phoneController = remember {
                PhoneController(appManager)
            }

            val assistantBrain = remember {
                AssistantBrain(
                    tts = tts,
                    phoneController = phoneController
                )
            }

            val speechRecognizer = remember {
                SpeechRecognitionManager(this)
            }

            SuryaAssistantTheme {

                HomeScreen(
                    tts = tts,
                    speechRecognitionManager = speechRecognizer,
                    assistantBrain = assistantBrain
                )

            }

        }

    }

    private fun requestMicrophonePermission() {

        if (
            ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.RECORD_AUDIO
            ) != PackageManager.PERMISSION_GRANTED
        ) {

            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.RECORD_AUDIO),
                RECORD_AUDIO_PERMISSION
            )

        }

    }

}