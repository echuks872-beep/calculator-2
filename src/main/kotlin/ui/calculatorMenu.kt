package org.example.ui

import org.example.parser.Parser
import org.example.parser.Tokenizer

fun calculatorMenu() {

    println()
    println()
    println("Enter Expression You Want To Calculate e.g (2*3+1/5). Input '$' to Exit.")

    while (true) {

        println("Enter Expression:")

        val expression = readln().trim()

        if (expression == "$") {

            mainMenu()
            return

        } else {

            try {

                val tokenizer = Tokenizer()

                val tokens = tokenizer.tokenize(expression)

                val parser = Parser(tokens)

                val answer = parser.parse()

                println("Answer = $answer")

            } catch (e: Exception) {

                println("Error: ${e.message}")

            }
        }
    }
}