import java.util.Scanner;
import java.util.Random;

public class NumberGuessingGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int secretNumber = random.nextInt(100) + 1; // 1 to 100
        int attempts = 0;
        int maxAttempts = 7;
        boolean guessedCorrectly = false;

        System.out.println("===================================");
        System.out.println("   Welcome to Number Guessing Game!");
        System.out.println("===================================");
        System.out.println("I'm thinking of a number between 1 and 100.");
        System.out.println("You have " + maxAttempts + " attempts. Good luck!\n");

        while (attempts < maxAttempts) {
            System.out.print("Attempt " + (attempts + 1) + "/" + maxAttempts + " - Enter your guess: ");
            int guess = scanner.nextInt();
            attempts++;

            if (guess == secretNumber) {
                guessedCorrectly = true;
                break;
            } else if (guess < secretNumber) {
                System.out.println("Too low! Try a higher number.\n");
            } else {
                System.out.println("Too high! Try a lower number.\n");
            }
        }

        System.out.println();
        if (guessedCorrectly) {
            System.out.println("🎉 Congratulations! You guessed it in " + attempts + " attempt(s)!");
        } else {
            System.out.println("😢 Out of attempts! The number was: " + secretNumber);
        }
        System.out.println("===================================");

        scanner.close();
    }
}
