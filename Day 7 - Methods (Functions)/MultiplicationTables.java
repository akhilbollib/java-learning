import java.util.*;
public class Tables{
    static void printTable(int n){
        for (int i = 1; i <= 10; i++){
            System.out.println(n + " * " + i + " = " + (n * i));
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num;
        System.out.print("Enter any number: ");
        num = sc.nextInt();
        printTable(num);
    }
}