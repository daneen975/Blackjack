/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package coe318.lab5;

public class Card implements Comparable {
  //Symbolic constants

  public static final int CLUB = 0;
  public static final int DIAMOND = 1;
  public static final int HEART = 2;
  public static final int SPADE = 3;

  //instance variables 
  int rank, suit;
  boolean faceUp; 
  String suitString, rankString;
  /**
   * Construct a card of the given rank, suit and whether it is faceup or
   * facedown. The rank is an integer from 2 to 14. Numbered cards (2 to 10)
   * have a rank equal to their number. Jack, Queen, King and Ace have the ranks
   * 11, 12, 13, and 14 respectively. The suit is an integer from 0 to 3 for
   * Clubs, Diamonds, Hearts and Spades respectively.
   *
   * @param rank
   * @param suit
   * @param faceUp
   */
  public Card(int rank, int suit, boolean faceUp) {
    this.rank = rank;
    this.suit = suit;
    this.faceUp = faceUp;
    switch (suit) {
          
          case 0 :
              suitString = "Clubs";
              break;
          case 1 : 
               suitString = "Diamonds";
               break;
          case 2: 
              suitString = "Hearts";
              break;
          case 3:
          suitString = "Spades";
          break;
    }
    //if the rank is less than 11 then the rank is equal to their number
    if (rank < 11) { 
       this.rankString = Integer.toString(rank);
   }
    else if(rank>=11){
        switch (rank) {
          
          case 11 :
              this.rankString = "Jack";
              break;
          case 12 : 
               this.rankString = "Queen";
               break;
          case 13: 
              this.rankString = "King";
              break;
          case 14:
          this.rankString = "Ace";
          break;
        }
    }
  }

  /**
   * @return the faceUp
   */
  public boolean isFaceUp() {
    return faceUp; //FIX THIS
  }

  /**
   * @param faceUp the faceUp to set
   */
  public void setFaceUp(boolean faceUp) {
    this.faceUp= faceUp;
  }

  /**
   * @return the rank
   */
  public int getRank() {
    return rank; //FIX THIS
  }

  /**
   * @return the suit
   */
  public int getSuit() {
    return suit;//FIX THIS
  }

  @Override
  public boolean equals(Object ob) {
    if (!(ob instanceof Card)) { //checks if the object is a card, if it isnt return false
      return false;
    }
    Card c = (Card) ob;
    if (this.getRank() == c.getRank() && this.getSuit() == c.getSuit()) { //checks if rank of this card and compared card is the same and returns true if it is
        return true; //FIX THIS
    }
    else { //returns false finally if cards dont have same rank and suit 
        return false;
    }
  }

  @Override
  public int hashCode() {//DO NOT MODIFY
    int hash = 7;
    hash = 31 * hash + this.getRank();
    hash = 31 * hash + this.getSuit();
    return hash;
  }

  @Override
  public int compareTo(Object obj) {//DO NOT MODIFY
    return compareTo((Card) obj);
  }

  public int compareTo(Card c) {
    if (this.getRank() != c.getRank()) { //if the card rank will not equal to each other 
          if (this.getRank() < c.getRank()) {  //if this card rank is smaller then return -1
              return -1;
          }
          else  { //if this card rank is bigger then return 1
              return 1;
          }
      }
    else if (this.getRank()== c.getRank()) { //if the ranks are equal 
          
          if(this.getSuit() == c.getSuit()) { //if the suits are equal, return 0 for equal 
              return 0;
          }
          else if (this.getSuit() < c.getSuit()) { //if this card has a less suit return -1
              return -1;
          }
          else if (this.getSuit()> c.getSuit()){ //if the suits arent equal or the this card isnt bigger suit then return 1
          return 1;
            }
      }
        return 0;
  }

  /**
   * Return the rank as a String. For example, the 3 of Hearts produces the
   * String "3". The King of Diamonds produces the String "King".
   *
   * @return the rank String
   */
  public String getRankString() {
     return this.rankString;
  }

  /**
   * Return the suit as a String: "Clubs", "Diamonds", "Hearts" or "Spades".
   *
   * @return the suit String
   */
  public String getSuitString() {
    return this.suitString;
  }

  /**
   * Return "?" if the card is facedown; otherwise, the rank and suit of the
   * card.
   *
   * @return the String representation
   */
  @Override
  public String toString() {

    if (this.faceUp == false) {
          return "?";
      }
      else {
          return this.getRankString() + " of " +  this.getSuitString();
      }
    
  }

  public static void main(String[] args) {
    //Create 5 of clubs
    Card club5 = new Card(5, 0, true);
    System.out.println("club5: " + club5);
    Card spadeAce = new Card(14, SPADE, true);
    System.out.println("spadeAce: " + spadeAce);
    System.out.println("club5 compareTo spadeAce: "
            + club5.compareTo(spadeAce));
    System.out.println("club5 compareTo club5: "
            + club5.compareTo(club5));
    System.out.println("club5 equals spadeAce: "
            + club5.equals(spadeAce));
    System.out.println("club5 equals club5: "
            + club5.equals(club5));
  }
}
