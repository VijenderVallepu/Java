import java.util.Scanner;
import java.util.Random;

class GunGame {
    // Player class to encapsulate player properties
    static class Player {
        String name;
        int lives = 3;
        int bullets = 0;
        boolean isShielded = false;

        Player(String name) {
            this.name = name;
        }

        void reload() {
            bullets++;
            System.out.println(name + " reloaded. Bullets now: " + bullets);
        }

        void shoot(Player opponent) {
            if (bullets > 0) {
                bullets--;
                if (opponent.isShielded) {
                    System.out.println(opponent.name + " shielded the shot!");
                } else {
                    opponent.lives--;
                    System.out.println(name + " shot " + opponent.name + "! Lives left: " + opponent.lives);
                }
            } else {
                System.out.println(name + " tried to shoot but has no bullets!");
            }
        }

        void shield() {
            isShielded = true;
            System.out.println(name + " is shielding this turn!");
        }

        void resetShield() {
            isShielded = false;
        }

        boolean isAlive() {
            return lives > 0;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("Welcome to the Gun Game!");
        System.out.print("Enter your name: ");
        String playerName = scanner.nextLine();

        Player player = new Player(playerName);
        Player bot = new Player("Bot");

        System.out.println("Game starts now! You have 3 lives. Choose your actions wisely!");

        while (player.isAlive() && bot.isAlive()) {
            System.out.println("\nYour turn:");
            System.out.println("1. Shoot\n2. Reload\n3. Shield");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();

            player.resetShield();
            bot.resetShield();

            // Player's action
            switch (choice) {
                case 1 -> player.shoot(bot);
                case 2 -> player.reload();
                case 3 -> player.shield();
                default -> System.out.println("Invalid choice! You lost your turn.");
            }

            // Bot's turn
            if (bot.isAlive()) {
                int botChoice = random.nextInt(3) + 1; // Random choice between 1 and 3
                System.out.println("\nBot's turn:");
                switch (botChoice) {
                    case 1 -> bot.shoot(player);
                    case 2 -> bot.reload();
                    case 3 -> bot.shield();
                }
            }

            // Show status
            System.out.println("\nCurrent Status:");
            System.out.println(player.name + " - Lives: " + player.lives + ", Bullets: " + player.bullets);
            System.out.println(bot.name + " - Lives: " + bot.lives + ", Bullets: " + bot.bullets);
        }

        // Determine winner
        if (player.isAlive()) {
            System.out.println("\nCongratulations, " + player.name + "! You won the game!");
        } else {
            System.out.println("\nYou lost! Better luck next time.");
        }

        scanner.close();
    }
}
