import java.util.*;
public class Reverse{
    static int reverse(int num){
        int rev = 0;
            while (num > 0){
            int digit = num % 10 ;
            rev = rev * 10 + digit ;
            num /= 10 ;
        }
        return rev;
    }
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = sc.nextInt();
        int result = reverse(number);
        System.out.print("The reverse of number " + number + " is: " + result);
        sc.close();
    }
}