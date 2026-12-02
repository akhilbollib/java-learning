import java.util.Scanner;
public class userinput1{
    public static void main (String args[]){
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        System.out.print("Enter your age: ");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.print("Favourite programming language: ");
        String lang = sc.nextLine();
        System.out.println("\n\nHello " +name);
        System.out.println("You are " + age + " years old.");
        System.out.println("You like " +lang);
    }
}