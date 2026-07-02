package org.example.ui

//calling the tokenizer file
import org.example.parser.Tokenizer

fun calculatorMenu() {
    println()
    println()
    println("Enter Expression You Want To Calculate e.g (2*3+1/5). Input '$' to Exit.")
    while (true) {
        println("Enter Expression:  ")
        val expression = readln().trim()
        if (expression == "$") {
            mainMenu()
            println()
        } else {
            val tokenizer = Tokenizer()
        }
    }
}


