package org.example.ui

fun userManual(){
    val helpText = object{}. javaClass.getResourceAsStream("/how-to.md")!!.bufferedReader().readText()
    println(helpText)
    println()
    println("Press Enter To Continue: ")
    readln()
}