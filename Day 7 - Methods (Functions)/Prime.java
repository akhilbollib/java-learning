import java.util.*;
public class Prime{
    static int prime(int num){
        int count = 0;
        for (int i = 1; i <= num; i++){
            if(num % i == 0){
                count++;
            }
        }
        return count;
    }
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = sc.nextInt();
        int result = prime(number);
        if( result == 2){
            System.out.print("It is a prime number");
        }else{
            System.out.print("It is not a prime number");
        }
        sc.close();
    }
}