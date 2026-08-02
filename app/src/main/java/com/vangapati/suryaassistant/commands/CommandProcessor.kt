package com.vangapati.suryaassistant.commands

class CommandProcessor {

    enum class CommandType {
        GREETING,
        OPEN_APP,
        UNKNOWN
    }

    data class Command(
        val type: CommandType,
        val value: String = ""
    )

    fun process(text: String): Command {

        val input = text.lowercase().trim()

        return when {

            input == "hello" ||
                    input == "hi" ||
                    input == "hey" ||
                    input == "hey surya" ->

                Command(
                    CommandType.GREETING
                )

            input.startsWith("open ") ->

                Command(
                    CommandType.OPEN_APP,
                    input.removePrefix("open ").trim()
                )

            else ->

                Command(
                    CommandType.UNKNOWN
                )

        }

    }
}