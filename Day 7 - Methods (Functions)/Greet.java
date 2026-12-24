import java.util.*;
public class Greet{
    static void greet(String name) {
        System.out.println("Hello " + name);        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name;
        System.out.print("Enter your name: ");
        name = sc.nextLine();
        greet(name);
    }
}