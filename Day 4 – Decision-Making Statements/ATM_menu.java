import java.util.*;
public class ATM_menu{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int pin1 = 1234;
        double balance = 10000;
        System.out.print("Enter your PIN : ");
        int pin2 = sc.nextInt();
        if(pin1 == pin2){
            System.out.println("\n\nWelcome to ATM");
            System.out.println("1. Check Balance.");
            System.out.println("2. Deposit Money.");
            System.out.println("3. Withdraw Money.");
            System.out.println("4. Exit");
            System.out.print("Enter your choice : ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1 :
                    System.out.println("You have a balance of " + balance +" Rupees");
                break;
                case 2 :
                    System.out.println("Enter amount to be deposited : ");
                    double deposit = sc.nextDouble();
                    if(deposit > 0){
                        balance += deposit;
                        System.out.println("Amount successfully deposited");
                        System.out.println("Your balance is : " + balance);
                    }else{
                        System.out.println("Enter valid amount");
                    }
                break;
                case 3 :
                    System.out.println("Enter amount to be withdrawn : ");
                    double withdraw = sc.nextDouble();
                    if(withdraw > 0 && withdraw < balance){
                        balance -= withdraw;
                        System.out.println("Amount successfully withdrawn");
                        System.out.println("Your balance is : " + balance);
                    }else{
                        System.out.println("Invalid amount or Insufficient balance");
                    }
                break;
                case 4 :
                    System.out.println("Thank you!!!");
                break;
                default:
                System.out.println("Enter a valid choice!!!");
            }
            sc.close();
        }
    }
}