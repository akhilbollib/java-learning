import java.util.*;
public class Addition{
    static int add( int a, int b){
        return a + b;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1, n2;
        System.out.print("Enter first number: ");
        n1 = sc.nextInt();
        System.out.print("Enter second number: ");
        n2 = sc.nextInt();
        int result = add( n1, n2);
        System.out.print("Addition of two numbers is: " + result);
    }
}