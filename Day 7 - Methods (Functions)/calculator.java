import java.util.*;
public class calculator{
    static int add (int a, int b){
        return a + b;
    }
    static int sub (int a, int b){
        return a - b;
    }
    static int mul (int a, int b){
        return a * b;
    }
    static double div (int a, int b){
        if (b == 0){
        System.out.println("Cannot divide by 0");
        return 0;
        }
        else
        return (double) a / b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        System.out.print("Enter second number: ");
        int b = sc.nextInt();
        System.out.println("Addition of two numbers is: " + add(a , b));
        System.out.println("Subtraction of two numbers is: " + sub(a , b));
        System.out.println("Multiplication of two numbers is: " + mul(a, b));
        System.out.println("Division of two numbers is: " + div(a, b));
    sc.close();
    }
}