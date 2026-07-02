package org.example.parser
//creating a class that collects the list of tokens in our tokenizer file. tokens is the variable holding the list and the "List<Tokens>" is its type .


class Parser(tokens: List<Token>) {
    //a variable to hold the list in the tokens variable
    val items: List<Token> = tokens

    //telling the parser where to look at in the list of tokens
    var currentIndexInList = 0

    //the function acts as the eyes of the parser and it is using the private keyword because no code outside the Parser class will be using it and it is returning what it sees at the currentIndex in the items
    private fun look(): Token {
        var inspect = items[currentIndexInList]
        return inspect
    }

    private fun move() {
        currentIndexInList += 1
    }

    //
    private fun parseFactor(): Double {

        var currentToken = look()

        return when (currentToken.type) {

            TokenType.NUMBER -> {

                val number = currentToken.value.toDouble()

                move()

                number
            }

            else -> {
                throw IllegalArgumentException(
                    "Expected a number but found ${currentToken.type}"
                )
            }
        }
    }
}

