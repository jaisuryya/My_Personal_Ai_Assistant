package com.vangapati.suryaassistant.assistant

import com.vangapati.suryaassistant.commands.CommandProcessor
import com.vangapati.suryaassistant.commands.IntentType
import com.vangapati.suryaassistant.controller.PhoneController
import com.vangapati.suryaassistant.voice.TextToSpeechManager

class AssistantBrain(

    private val tts: TextToSpeechManager,
    private val phoneController: PhoneController

) {

    private val commandProcessor = CommandProcessor()

    fun processCommand(text: String) {

        val command = commandProcessor.process(text)

        when (command.type) {

            IntentType.GREETING -> {

                tts.speak(
                    "Hello Jai! How can I help you?"
                )

            }

            IntentType.OPEN_APP -> {

                val appName = command.value.trim()

                val success = phoneController.openApp(appName)

                if (success) {

                    tts.speak(
                        "Opening $appName, Jai."
                    )

                } else {

                    tts.speak(
                        "Sorry Jai. I couldn't find an app called $appName."
                    )

                }

            }

            IntentType.UNKNOWN -> {

                tts.speak(
                    "Sorry Jai. I don't understand that command yet."
                )

            }

        }

    }

}