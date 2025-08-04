package coe318.lab5;

import java.util.Scanner;

public class SimpleUI implements UserInterface {

private BlackjackGame game;
private Scanner user = new Scanner(System.in);

@Override
public void setGame(BlackjackGame game) {
this.game = game;
}

@Override
public void display() {
// Display House's and player's hands with formatting adjustments.
// Each hand will be displayed on separate lines with proper spacing.

System.out.println("\nHouse holds:");
for (Card card : game.getHouseCards().getCards()) {
System.out.println(card); // Each card on its own line.
}
System.out.println("\nYou hold:");
for (Card card : game.getYourCards().getCards()) {
System.out.println(card); // Each card on its own line.
}
}

@Override
public boolean hitMe() {
// Prompt user for another card with proper formatting.

System.out.print("\nAnother card? (y/n): ");
String input = user.nextLine().trim().toLowerCase();
return input.startsWith("y"); // Return true if user wants another card.
}

@Override
public void gameOver() {
// Display final results when game ends.

display(); // Show final hands.

int yourScore = game.score(game.getYourCards()); // Calculate scores.
int houseScore = game.score(game.getHouseCards());
System.out.println("\nGame over");
System.out.println("Your score: " + yourScore + ", House score: " + houseScore);

// Determine winner based on scores and display result.

if (yourScore > 21) {
System.out.println("You went over 21. The House wins.");
} else if (houseScore > 21) {
System.out.println("The House went over 21. You win!");
} else if (yourScore > houseScore) {
System.out.println("You win!");
} else if (houseScore > yourScore) {
System.out.println("The House wins.");
} else {
System.out.println("It's a tie. The House wins.");
}
}
}