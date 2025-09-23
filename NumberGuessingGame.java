import java.util.Random;
import java.util.Scanner;
public class NumberGuessingGame {
    private static final int MAX_ATTEMPTS = 10;
    private static final int RANGE = 100;
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int roundsPlayed = 0;
        int roundsWon = 0;
        boolean playAgain = true;
        System.out.println("🎮 Welcome to the Number Guessing Game!");
        System.out.println("I will pick a number between 1 and " + RANGE + ".");
        System.out.println("Your goal: Guess it within " + MAX_ATTEMPTS + " attempts.\n");
        while (playAgain) {
            roundsPlayed++;
            boolean roundWon = playRound(scanner, random);
            if (roundWon) {
                roundsWon++;
            }
            System.out.println("Score so far: " + roundsWon + "/" + roundsPlayed + " rounds won.");
            playAgain = askToPlayAgain(scanner);
            System.out.println();
        }
        System.out.println("Game Over! Thanks for playing.");
        System.out.println("Final Score: Rounds Played = " + roundsPlayed + ", Rounds Won = " + roundsWon);
        scanner.close();
    }
    private static boolean playRound(Scanner scanner, Random random) {
        int secretNumber = random.nextInt(RANGE) + 1;
        int attemptsLeft = MAX_ATTEMPTS;
        System.out.println("New Round Started! You have " + MAX_ATTEMPTS + " attempts.");
        while (attemptsLeft > 0) {
            int guess = getUserGuess(scanner);
            attemptsLeft--;
            if (guess == secretNumber) {
                System.out.println("Correct! The number was " + secretNumber + ".");
                System.out.println("You guessed it in " + (MAX_ATTEMPTS - attemptsLeft) + " attempts.");
                return true;
            } else if (guess < secretNumber) {
                System.out.println("Too low!");
            } else {
                System.out.println("Too high!");
            }

            if (attemptsLeft > 0) {
                System.out.println("Attempts left: " + attemptsLeft + "\n");
            } else {
                System.out.println("Out of attempts! The number was " + secretNumber + ".");
            }
        }
        return false;
    }
    private static int getUserGuess(Scanner scanner) {
        while (true) {
            System.out.print("Enter your guess (1–" + RANGE + "): ");
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number.");
                scanner.next();
                continue;
            }
            int guess = scanner.nextInt();
            if (guess < 1 || guess > RANGE) {
                System.out.println("Please enter a number between 1 and " + RANGE + ".");
            } else {
                return guess;
            }
        }
    }
    private static boolean askToPlayAgain(Scanner scanner) {
        System.out.print("Do you want to play another round? (yes/no): ");
        String response = scanner.next().trim().toLowerCase();
        return response.equals("yes") || response.equals("y");
    }
}
