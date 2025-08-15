import java.util.Random;
import java.util.Scanner;

public class CricketGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("Welcome to the Cricket Game!");
        System.out.println("Instructions:");
        System.out.println("1. Press any number between 1 to 6 to play a shot.");
        System.out.println("2. The computer will generate a random outcome.");
        System.out.println("3. If the outcome is 0, you're OUT!");

        int score = 0;
        boolean isPlaying = true;

        while (isPlaying) {
            System.out.print("Play your shot (Enter a number between 1 to 6): ");
            int playerShot = scanner.nextInt();

            // Validate input
            if (playerShot < 1 || playerShot > 6) {
                System.out.println("Invalid input! Please enter a number between 1 and 6.");
                continue;
            }

            int ballOutcome = random.nextInt(7); // Random number between 0 and 6

            if (ballOutcome == 0) {
                System.out.println("You're OUT!");
                isPlaying = false;
            } else {
                System.out.println("You scored " + ballOutcome + " runs!");
                score += ballOutcome;
            }
        }

        System.out.println("Game Over!");
        System.out.println("Your final score: " + score);

        scanner.close();
    }
}
