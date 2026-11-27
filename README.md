# High Card

High Card is a JavaFX game for one player against the computer. The idea came from using the `Card` class in UD0 to build a deck and turning that deck into a game. Each side draws a card per round, and the higher rank earns a point, with aces high and no points for a tie. The game shows both cards, the scores, and the final result when the deck runs out.

## Demo

![High Card gameplay](HighCard_Demo.gif)

## UML Diagram

![High Card class diagram](HighCard_UML.png)

The abstract `CardGame` holds the deck and players. Its `playRound()` method calls `playNextRound()`, which `HighCardGame` overrides to deal two cards and score the round. `HighCardGame` also stores the current cards, round count, and result. The models each have their own class, so an inner class is unnecessary. The standard name validation and the check for available cards handle invalid input and the end of the game without a custom exception.

## Wireframe

![High Card GUI wireframe](HighCard_Wireframe.png)

## Run

Open the Maven project in IntelliJ IDEA with JDK 23 and run `clean javafx:run` in the Maven tool window. On macOS or Linux, you can also run `sh ./mvnw clean javafx:run` from a terminal.
