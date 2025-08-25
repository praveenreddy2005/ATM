import java.util.Scanner;

public class ATM {
    private static int balance = 50000;
    private static String lastTransaction = "No transactions made";
    private static final int pin = 1234;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // PIN Verification
        System.out.print("Enter your PIN: ");
        int enteredPin = sc.nextInt();
        if (enteredPin != pin) {
            System.out.println("Access denied. Incorrect PIN.");
            return;
        }

        System.out.println("Welcome to the ATM!");

        while (true) {
            System.out.println("\n1. Withdraw Cash");
            System.out.println("2. Deposit Cash");
            System.out.println("3. Check Balance");
            System.out.println("4. View Last Transaction");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1: // Withdraw
                    System.out.print("Enter the amount to withdraw: ");
                    int withdraw = sc.nextInt();
                    if (withdraw > 0 && withdraw <= balance) {
                        balance -= withdraw;
                        lastTransaction = "You withdrew: Rs." + withdraw;
                        System.out.println("Withdrawal successful! Please collect your cash.");
                    } else if (withdraw > balance) {
                        System.out.println("Insufficient funds! Try a smaller amount.");
                    } else {
                        System.out.println("Invalid amount. Try again.");
                    }
                    break;
                case 2: // Deposit
                    System.out.print("Enter the amount to deposit: ");
                    int deposit = sc.nextInt();
                    if (deposit > 0) {
                        balance += deposit;
                        lastTransaction = "You deposited: Rs." + deposit;
                        System.out.println("Deposited successfully! Thank you.");
                    } else {
                        System.out.println("Invalid amount. Try again.");
                    }
                    break;
                case 3: // Check Balance
                    System.out.println("Your current balance is: Rs." + balance);
                    break;
                case 4: // Last Transaction
                    System.out.println("Last transaction: " + lastTransaction);
                    break;
                case 5: // Exit
                    System.out.println("Thank you for using the ATM. Have a great day!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice. Please select a valid option.");
            }
        }
    }
}
