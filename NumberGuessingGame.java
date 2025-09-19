import java.util.Random;
import java.util.Scanner;
public class NumberGuessingGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int roundsPlayed = 0;
        int roundsWon = 0;
        System.out.println("Welcome to the Number Guessing Game!");
        System.out.println("I have selected a number between 1 and 100.");
        boolean playAgain = true;
        while (playAgain) {
            int number = rand.nextInt(100) + 1; 
            int attemptsLeft = 10; 
            roundsPlayed++;
            System.out.println("\nNew Round Started! You have 10 attempts.");

            while (attemptsLeft > 0) {
                System.out.print("Enter your guess (1–100): ");
                int guess;
                if (!sc.hasNextInt()) {
                    System.out.println("Please enter a valid number.");
                    sc.next();
                    continue;
                }
                guess = sc.nextInt();
                attemptsLeft--;

                if (guess == number) {
                    System.out.println("Correct! The number was " + number + ".");
                    System.out.println("You guessed it in " + (10 - attemptsLeft) + " attempts.");
                    roundsWon++;
                    break;
                } else if (guess < number) {
                    System.out.println("Too low!");
                } else {
                    System.out.println("Too high!");
                }

                if (attemptsLeft > 0) {
                    System.out.println("Attempts left: " + attemptsLeft);
                } else {
                    System.out.println("Out of attempts! The number was " + number + ".");
                }
            }
            System.out.println("Score: " + roundsWon + "/" + roundsPlayed + " rounds won.");
            System.out.print("Do you want to play another round? (yes/no): ");
            String response = sc.next().toLowerCase();
            playAgain = response.equals("yes") || response.equals("y");
        }
        System.out.println("Thanks for playing! Final Score:");
        System.out.println("Rounds Played: " + roundsPlayed + ", Rounds Won: " + roundsWon);
        sc.close();
    }
}
