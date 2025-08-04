package coe318.lab5;

import java.util.Scanner;

public class SimpleUI implements UserInterface {
    private BlackjackGame game;
    private Scanner user = new Scanner(System.in);

  @Override
    public void setGame(BlackjackGame game) {
        this.game = game;
    }
    
    //Will display house card and player card
  @Override
    public void display() {
       System.out.println("House's Cards: ");
          System.out.println(game.getHouseCards());
          System.out.println("Your Cards: " );
          System.out.println(game.getYourCards());
    }

  @Override
    public boolean hitMe() {
         System.out.print("Add a card to your deck? Type y or n ");
        String input = user.next();
       
        while (!input.equalsIgnoreCase("y") && !input.equalsIgnoreCase("n")) {
            System.out.print("Invalid input. Do you want another card? (y/n): ");
            input = user.nextLine();
        }
        boolean proceed = false;
        
        if(input.equals("y")){
            proceed=true;
        }
        return proceed;
    }

  @Override
    public void gameOver() {
      System.out.println("The game is over! Here are the cards");
        display();
        System.out.println("Your score is: " + game.score(game.getYourCards()));
        System.out.println("House's score is: " + game.score(game.getHouseCards()));
        
        if (game.score(game.getYourCards()) > 21 || game.score(game.getYourCards()) == game.score(game.getHouseCards()) ) { //if your cards score is greater than 21 or its equal to house score
            System.out.println("You lost");
        }
        else { //if you win 
            System.out.println("You win");
        }
  
        

        //FIX THIS
    }

}