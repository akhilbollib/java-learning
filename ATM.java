import java.util.*;

public class ATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int correctPin = 1234;
        int attempts = 0;
        boolean loggedIn = false;
        double balance = 10000;

        // Verification
        while (attempts < 3) {
            System.out.print("Enter your Pin : ");
            int pin = sc.nextInt();
            if (pin == correctPin) {
                loggedIn = true;
                break;
            } else {
                attempts++;
                System.out.println("Incorrect pin");
                System.out.println("Attempts left : " + (3 - attempts));
            }
        }

        if (loggedIn) {
            int choice;
            do {
                System.out.println("\n===ATM MENU===");
                System.out.println("1.Check balance");
                System.out.println("2.Withdraw Money");
                System.out.println("3.Deposit Money");
                System.out.println("4.Exit");
                System.out.print("Enter your choice : ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        System.out.println("Balance : " + balance);
                        break;
                    case 2:
                        System.out.print("Enter withdrawal amount : ");
                        double withdraw = sc.nextDouble();
                        if (withdraw > 0 && withdraw <= balance) {
                            balance -= withdraw;
                            System.out.println("Withdraw successful!");
                        } else {
                            System.out.println("Invalid amount or insufficient balance.");
                        }
                        break;
                    case 3:
                        System.out.print("Enter deposit amount : ");
                        double deposit = sc.nextDouble();
                        if (deposit > 0) {
                            balance += deposit;
                            System.out.println("Deposit Successful");
                        } else {
                            System.out.println("Invalid Amount");
                        }
                        break;
                    case 4:
                        System.out.println("Thank you for using ATM!");
                        break;
                    default:
                        System.out.println("Invalid choice!");
                }
            } while (choice != 4);
        } else {
            System.out.println("Your account is locked. Please contact your bank.");
        }

        sc.close();
    }
}