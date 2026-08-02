package com.vangapati.suryaassistant.commands

class CommandProcessor {

    fun process(text: String): ParsedCommand {

        val input = text.lowercase().trim()

        return when {

            input == "hello" ||
                    input == "hi" ||
                    input == "hey" ||
                    input == "hey surya" ->

                ParsedCommand(
                    type = IntentType.GREETING,
                    value = ""
                )

            input.startsWith("open ") ->

                ParsedCommand(
                    type = IntentType.OPEN_APP,
                    value = input.removePrefix("open ").trim()
                )

            else ->

                ParsedCommand(
                    type = IntentType.UNKNOWN,
                    value = ""
                )

        }

    }

}