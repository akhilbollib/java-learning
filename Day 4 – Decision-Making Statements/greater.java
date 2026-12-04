import java.util.*;
public class greater{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two numbers to compare");
        System.out.print("Enter 1st number : ");
        int num1 = sc.nextInt();
        System.out.print("Enter 2nd number : ");
        int num2 = sc.nextInt();
        if (num1 > num2){
            System.out.println("Number 1 is greater than Number 2");
        }else if (num1 < num2){
            System.out.println("Number 2 is geater than Number 1");
        }else if (num1 == num2){
            System.out.println("Both Numbers are equal");
        }else{
            System.out.println("Enter valid numbers!!!");
        }
        sc.close();
    }
}