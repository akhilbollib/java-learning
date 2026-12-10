import java.util.*;
public class sum_of_digits{
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any number: ");
        int number = sc.nextInt();
        int sum = 0;
        while (number > 0){
            int digit = number % 10;
            sum += digit;
            number = number / 10;
        }
        System.out.println("sum of digits is : " + sum);
        sc.close();
    }
}