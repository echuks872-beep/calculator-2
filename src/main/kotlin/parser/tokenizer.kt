package org.example.parser


// A class that looks for familiar tokens in the expression
class Tokenizer {
    //A function that collects a string  and returns a list of tokens
    fun tokenize(expression: String): List<Token> {

        //An empty mutable list that has been assigned to a variable tokens
        var tokens = mutableListOf<Token>()
        //A variable to keep stacking the numbers till we get to a whitespace or operator so it knows "10" is different from "1" "0"
        var currentNumber = ""
        //it does the same thing the currentNumber variable does but for letters in cases of "sqrt","cbrt","root" operators .
        var currentLetter = ""

         //For every character in the expression from the user
        for (character in expression) {

            //Checking for the tokens that are integers
            if (character.isDigit()) {
                // If the character is a digit add it to the current number variable
                currentNumber += character
            } else if (character.isLetter()) {
                //if the character is a letter then add it to the currentLetter variable
                currentLetter += character

            } else {
                //checks if the currentNumber variable is not empty and then creates a number token and adds it to our tokens list
                if (currentNumber.isNotEmpty()) {

                    tokens.add(Token(TokenType.NUMBER, currentNumber))

                    currentNumber = ""

                }
                //checks if the currentLetter variable is not empty
                if (currentLetter.isNotEmpty()) {
                    //Now check if the value of the currentLetter can be recognized and if it can create a token for it
                    when (currentLetter.lowercase()) {

                        "sqrt" -> tokens.add(Token(TokenType.SQRT, currentLetter))

                        "cbrt" -> tokens.add(Token(TokenType.CBRT, currentLetter))

                        "root" -> tokens.add(Token(TokenType.ROOT, currentLetter))

                        "log" -> tokens.add(Token(TokenType.LOGARITHM, currentLetter))

                        "exp" -> tokens.add(Token(TokenType.EXPONENTIATION, currentLetter))

                        else ->
                            throw IllegalArgumentException(
                                "Unknown function: $currentLetter"
                            )
                    }

                    currentLetter = ""
                }
                //creates token for the operators
                when (character) {
                    '+' -> tokens.add(Token(TokenType.PLUS, "+"))
                    '-' -> tokens.add(Token(TokenType.MINUS, "-"))
                    '/' -> tokens.add(Token(TokenType.DIVISION, "/"))
                    '*' -> tokens.add(Token(TokenType.MULTIPLICATION, "*"))
                    '(' -> tokens.add(Token(TokenType.LEFT_PARENTHESIS, "("))
                    ')' -> tokens.add(Token(TokenType.RIGHT_PARENTHESIS, ")"))
                    ' ' -> {// Ignore spaces
                    }

                    else ->
                        throw IllegalArgumentException(
                            "Unknown function: $character"
                        )


                }


            }


        }
        return tokens
    }

}

