import java.util.*;
public class Factorial{
    static long factorial(long num){
        long fact = 1;
        for(long i = 1; i <= num; i++){
            fact *= i;
        }
        return fact;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        long number = sc.nextLong();
        long result = factorial(number);
        System.out.println("the factorial of " + number + " is : " + result);
        sc.close();
    }
}