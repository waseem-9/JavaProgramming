package NumberGuessingGame;

import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Random random = new Random();
		
		//Generate Random Number Between 1 to 100;
		int GuessNumber=random.nextInt(100)+1;
		int UserGuess=0;
		int attempts=0;
		
		
		System.out.println("🎮 Welcome to the Number Guessing Game!");
        System.out.println("I have selected a number between 1 and 100.");
        System.out.println("Can you guess what it is?");

        //Loop Until Number Guess Correctly;
        while(UserGuess != GuessNumber ) {
        	System.out.println("Enter Number");
        	UserGuess= sc.nextInt();
        	attempts++;
        	
        	
        	
        	if (UserGuess < GuessNumber) {
                System.out.println("Too low! Try again.");
            } else if (UserGuess > GuessNumber) {
                System.out.println("Too high! Try again.");
            } else {
                System.out.println("🎉 Congratulations! You guessed it right!");
                System.out.println("The number was: " + GuessNumber);
                System.out.println("You took " + attempts + " attempts.");
            }
        	
        }
        
	}
}
