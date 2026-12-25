import java .util.*;
public class FindMaximum{
    static void findMax(int a, int b, int c){
        int max = a;
        if (b > max){
            System.out.println(b + " is the maximum element");
        }else if (c > max){
            System.out.println(c + " is the maximum element");
        }else{
            System.out.println(a + " is the maximum element");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1, n2, n3;
        System.out.print("Enter first element: ");
        n1 = sc.nextInt();
        System.out.print("Enter second element: ");
        n2 = sc.nextInt();
        System.out.print("Enter third element: ");
        n3 = sc.nextInt();
        findMax(n1, n2, n3);
    }
}