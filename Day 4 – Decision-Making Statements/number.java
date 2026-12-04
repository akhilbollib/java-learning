import java.util.*;
public class number{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any number : ");
        long num = sc.nextInt();
        if(num > 0){
            System.out.println("It is a positive number");
        }else if (num == 0){
            System.out.println("It is 0");
        }else if(num < 0){
            System.out.println("It is a negative number");
        }
        else{
            System.out.println("Enter a number");
        }
    }
}