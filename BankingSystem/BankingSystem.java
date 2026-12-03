
import java.util.Scanner;

public class BankingSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String name = "";
        int accountNumber = 0;
        double balance = 0;
        int choice;

        do {
            System.out.println("\n===== BANKING SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. Account Details");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    sc.nextLine();

                    System.out.print("Enter your name: ");
                    name = sc.nextLine();

                    System.out.print("Enter account number: ");
                    accountNumber = sc.nextInt();

                    System.out.print("Enter initial deposit: ");
                    balance = sc.nextDouble();

                    if (balance < 0) {
                        System.out.println("Invalid deposit!");
                        balance = 0;
                    } else {
                        System.out.println("Account created successfully!");
                    }
                    break;

                case 2:
                    if (accountNumber == 0) {
                        System.out.println("Please create an account first!");
                        break;
                    }

                    System.out.print("Enter deposit amount: ");
                    double deposit = sc.nextDouble();

                    if (deposit > 0) {
                        balance += deposit;
                        System.out.println("Money deposited successfully!");
                    } else {
                        System.out.println("Invalid amount!");
                    }
                    break;

                case 3:
                    if (accountNumber == 0) {
                        System.out.println("Please create an account first!");
                        break;
                    }

                    System.out.print("Enter withdrawal amount: ");
                    double withdraw = sc.nextDouble();

                    if (withdraw > 0 && withdraw <= balance) {
                        balance -= withdraw;
                        System.out.println("Withdrawal successful!");
                    } else {
                        System.out.println("Insufficient balance or invalid amount!");
                    }
                    break;

                case 4:
                    if (accountNumber == 0) {
                        System.out.println("Please create an account first!");
                    } else {
                        System.out.println("Available Balance: Rs." + balance);
                    }
                    break;

                case 5:
                    if (accountNumber == 0) {
                        System.out.println("Please create an account first!");
                    } else {
                        System.out.println("\n--- Account Details ---");
                        System.out.println("Name: " + name);
                        System.out.println("Account Number: " + accountNumber);
                        System.out.println("Balance: Rs." + balance);
                    }
                    break;

                case 6:
                    System.out.println("Thank you for using our bank!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
