package org.example.parser

class Tokenizer {

    fun tokenize(expression: String): List<Token> {

        val tokens = mutableListOf<Token>()
        var currentNumber = ""
        var currentLetter = ""

        for (character in expression) {

            if (character.isDigit()) {
                currentNumber += character
            }

            else if (character.isLetter()) {
                currentLetter += character
            }

            else {

                // flush number
                if (currentNumber.isNotEmpty()) {
                    tokens.add(Token(TokenType.NUMBER, currentNumber))
                    currentNumber = ""
                }

                // flush letters
                if (currentLetter.isNotEmpty()) {
                    when (currentLetter.lowercase()) {

                        "sqrt" -> tokens.add(Token(TokenType.SQRT, currentLetter))
                        "cbrt" -> tokens.add(Token(TokenType.CBRT, currentLetter))
                        "root" -> tokens.add(Token(TokenType.ROOT, currentLetter))
                        "log" -> tokens.add(Token(TokenType.LOGARITHM, currentLetter))
                        "exp" -> tokens.add(Token(TokenType.EXPONENTIATION, currentLetter))

                        else -> throw IllegalArgumentException("Unknown function: $currentLetter")
                    }
                    currentLetter = ""
                }

                when (character) {
                    '+' -> tokens.add(Token(TokenType.PLUS, "+"))
                    '-' -> tokens.add(Token(TokenType.MINUS, "-"))
                    '/' -> tokens.add(Token(TokenType.DIVISION, "/"))
                    '*' -> tokens.add(Token(TokenType.MULTIPLICATION, "*"))
                    '(' -> tokens.add(Token(TokenType.LEFT_PARENTHESIS, "("))
                    ')' -> tokens.add(Token(TokenType.RIGHT_PARENTHESIS, ")"))
                    ' ' -> {}

                    else -> throw IllegalArgumentException("Unknown function: $character")
                }
            }
        }

        // 🔥 CRITICAL FIX: flush remaining buffer AFTER loop
        if (currentNumber.isNotEmpty()) {
            tokens.add(Token(TokenType.NUMBER, currentNumber))
        }

        if (currentLetter.isNotEmpty()) {
            when (currentLetter.lowercase()) {

                "sqrt" -> tokens.add(Token(TokenType.SQRT, currentLetter))
                "cbrt" -> tokens.add(Token(TokenType.CBRT, currentLetter))
                "root" -> tokens.add(Token(TokenType.ROOT, currentLetter))
                "log" -> tokens.add(Token(TokenType.LOGARITHM, currentLetter))
                "exp" -> tokens.add(Token(TokenType.EXPONENTIATION, currentLetter))

                else -> throw IllegalArgumentException("Unknown function: $currentLetter")
            }
        }

        tokens.add(Token(TokenType.EOF, ""))
        return tokens
    }
}