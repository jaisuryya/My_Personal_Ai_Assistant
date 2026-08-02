package com.vangapati.suryaassistant.assistant

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.vangapati.suryaassistant.voice.SpeechRecognitionManager
import com.vangapati.suryaassistant.voice.TextToSpeechManager

@Composable
fun HomeScreen(

    tts: TextToSpeechManager,

    speechRecognitionManager: SpeechRecognitionManager,

    assistantBrain: AssistantBrain

) {

    var recognizedText by remember {
        mutableStateOf("")
    }

    var status by remember {
        mutableStateOf("Ready")
    }

    Surface(
        modifier = Modifier.fillMaxSize()
    ) {

        Column(

            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),

            horizontalAlignment = Alignment.CenterHorizontally,

            verticalArrangement = Arrangement.Center

        ) {

            Text(
                text = "SURYA ASSISTANT",
                fontSize = 30.sp
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "🤖",
                fontSize = 80.sp
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = status,
                fontSize = 18.sp
            )

            Spacer(modifier = Modifier.height(15.dp))

            Text(
                text = if (recognizedText.isBlank())
                    "Say something..."
                else
                    recognizedText,

                fontSize = 22.sp
            )

            Spacer(modifier = Modifier.height(40.dp))

            Button(

                onClick = {

                    status = "Listening..."

                    speechRecognitionManager.startListening(

                        onResult = { speech ->

                            recognizedText = speech

                            status = "Processing..."

                            assistantBrain.processCommand(speech)

                            status = "Ready"

                        },

                        onError = {

                            status = "Speech Recognition Error"

                        }

                    )

                }

            ) {

                Text("🎤 Start Listening")

            }

        }

    }

}