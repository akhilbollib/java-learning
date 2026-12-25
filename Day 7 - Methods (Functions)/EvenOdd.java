import java.util.*;
public class EvenOdd{
    static void isEven(int number) {
       String message = (number % 2 == 0) ? "It is an even number" : "It is an odd number";
       System.out.println(message);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num;
        System.out.print("Enter any number: ");
        num = sc.nextInt();
        isEven(num);
    }
}