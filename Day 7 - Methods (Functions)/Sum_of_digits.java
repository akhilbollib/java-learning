import java.util.*;
public class Sum_of_digits{
    static int sum_digits(int number){
        int sum = 0;
        while(number > 0){
            int digit = number % 10;
            sum += digit;
            number /= 10;
        }
        return sum;
    }
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int result = sum_digits(num);
        System.out.print("The sum of digits is: " + result);
    }
}