import java.util.Scanner;

// Define the ATM class
public class ATM {
    private static int balance = 10000; // Default balance

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nATM Menu:");
            System.out.println("1. Withdraw Money");
            System.out.println("2. Deposit Money");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter amount to withdraw: ");
                    int withdrawAmount = scanner.nextInt();
                    withdraw(withdrawAmount);
                    break;
                case 2:
                    System.out.print("Enter amount to deposit: ");
                    int depositAmount = scanner.nextInt();
                    deposit(depositAmount);
                    break;
                case 3:
                    checkBalance();
                    break;
                case 4:
                    System.out.println("Thank you for using the ATM!");
                    return;
                default:
                    System.out.println("Invalid choice. Please choose again.");
            }
        }
    }

    // Method to withdraw money
    public static void withdraw(int amount) {
        if (amount > balance) {
            System.out.println("Insufficient funds. Withdrawal failed.");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful. Your account balance is: " + balance);
        }
    }

    // Method to deposit money
    public static void deposit(int amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount. Deposit failed.");
        } else {
            balance += amount;
            System.out.println("Deposit successful. Your account balance is: " + balance);
        }
    }

    // Method to check balance
    public static void checkBalance() {
        System.out.println("Your current account balance is: " + balance);
    }
}
