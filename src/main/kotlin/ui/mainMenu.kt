package org.example.ui


fun mainMenu() {

    println("=================================================")
    println("Calculator")
    println("=================================================")
    println()
    println("1. Start Calculator")
    println("2. View History(Not Available)")
    println("3. Clear History(Not Available)")
    println("4. Help(Not Available)")
    println("5. Exit")
    println()

    // collecting user input for option.
    var choice: Int? = null

    while (choice == null) {
        println("Enter Your Choice: ")
        var input = readln().toIntOrNull()
        if (choice == null && input in 0..4) {
            choice = input
        } else {
            println("The Option You Picked Is Not Available,Please Pick A Valid Option..")
        }
        when (choice) {
            1 -> calculatorMenu()
            2 -> println()
            3 -> println("You Have Cleared Your History")
            4 -> println("Help?")
            5 -> println(" Byee,Hope to See Your Again ")
        }
    }
}
