package org.example.parser

import kotlin.math.cbrt
import kotlin.math.sqrt

class Parser(tokens: List<Token>) {

    private val items: List<Token> = tokens
    private var currentIndexInList = 0

    private fun look(): Token {
        return if (currentIndexInList < items.size) {
            items[currentIndexInList]
        } else {
            Token(TokenType.EOF, "")
        }
    }

    private fun move() {
        if (currentIndexInList < items.size) {
            currentIndexInList++
        }
    }

    private fun parseFactor(): Double {

        val currentToken = look()

        return when (currentToken.type) {

            TokenType.NUMBER -> {
                val number = currentToken.value.toDouble()
                move()
                number
            }

            TokenType.LEFT_PARENTHESIS -> {
                move()

                val value = parseExpression()

                if (look().type != TokenType.RIGHT_PARENTHESIS) {
                    throw IllegalArgumentException("Missing closing parenthesis.")
                }

                move()
                value
            }

            TokenType.SQRT -> {
                move()

                val value = parseFactor()

                if (value < 0) {
                    throw IllegalArgumentException("Cannot compute square root of negative number.")
                }

                sqrt(value)
            }

            TokenType.CBRT -> {
                move()
                cbrt(parseFactor())
            }

            TokenType.MINUS -> {
                move()
                -parseFactor()
            }

            TokenType.PLUS -> {
                move()
                parseFactor()
            }

            TokenType.EOF -> {
                throw IllegalArgumentException("Unexpected end of expression")
            }

            else -> {
                throw IllegalArgumentException(
                    "Unexpected token '${currentToken.value}'. Expected a number, function, or '(' expression."
                )
            }
        }
    }

    private fun parseTerm(): Double {

        var result = parseFactor()

        while (look().type == TokenType.MULTIPLICATION ||
            look().type == TokenType.DIVISION
        ) {

            val operator = look()
            move()

            val right = parseFactor()

            when (operator.type) {

                TokenType.MULTIPLICATION -> result *= right

                TokenType.DIVISION -> {
                    if (right == 0.0) {
                        throw IllegalArgumentException("Cannot divide by zero.")
                    }
                    result /= right
                }

                else -> {}
            }
        }

        return result
    }

    private fun parseExpression(): Double {

        var result = parseTerm()

        while (look().type == TokenType.PLUS ||
            look().type == TokenType.MINUS
        ) {

            val operator = look()
            move()

            val right = parseTerm()

            when (operator.type) {

                TokenType.PLUS -> result += right
                TokenType.MINUS -> result -= right
                else -> {}
            }
        }

        return result
    }

    fun parse(): Double {

        if (look().type == TokenType.EOF) {
            throw IllegalArgumentException("Empty expression")
        }

        val result = parseExpression()

        if (look().type != TokenType.EOF) {
            throw IllegalArgumentException(
                "Unexpected token '${look().value}' at end of expression"
            )
        }

        return result
    }
}