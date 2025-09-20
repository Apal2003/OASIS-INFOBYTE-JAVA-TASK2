// Java Program to demonstrate the Number Guessing Game with multiple rounds and scoring
import java.util.Scanner;
import java.util.Random;

public class task2 {

    // Method to run one round of the guessing game
    public static int guessingNumberGame(Scanner sc)
    {
        Random rand = new Random();
        int number = rand.nextInt(100) + 1;  // Random number between 1 and 100
        int maxAttempts = 5;
        int score = 0;

        System.out.println("\nA number is chosen between 1 and 100.");
        System.out.println("You have " + maxAttempts + " attempts to guess the correct number.");

        for (int attempt = 1; attempt <= maxAttempts; attempt++) {
            System.out.print("Attempt " + attempt + " - Enter your guess: ");
            
            int guess;
            // Validate input
            while (!sc.hasNextInt()) {
                System.out.print("Invalid input. Please enter a number: ");
                sc.next(); // discard invalid input
            }
            guess = sc.nextInt();

            if (guess == number) {
                System.out.println("🎉 Congratulations! You guessed the correct number.");
                score = (maxAttempts - attempt + 1) * 10; // Higher score for fewer attempts
                System.out.println("You earned " + score + " points this round.");
                return score;
            } else if (guess < number) {
                System.out.println("The number is greater than " + guess + ".");
            } else {
                System.out.println("The number is less than " + guess + ".");
            }
        }

        // If all attempts used and not guessed
        System.out.println("You've used all attempts. The correct number was: " + number);
        System.out.println("You earned 0 points this round.");
        return 0;
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int totalScore = 0;
        String playAgain;

        System.out.println("===  Welcome to the Number Guessing Game! ===");

        // Play multiple rounds
        do {
            int roundScore = guessingNumberGame(sc);
            totalScore += roundScore;

            System.out.print("\nDo you want to play another round? (yes/no): ");
            playAgain = sc.next();
        } while (playAgain.equalsIgnoreCase("yes"));

        System.out.println("\n Game Over! Your total score: " + totalScore + " points.");
        System.out.println("Thank you for playing!");

        sc.close();
    }
}