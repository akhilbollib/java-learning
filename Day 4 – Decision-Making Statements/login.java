import java.util.*;
public class login{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String username = "admin";
        String password = "java123";
        System.out.print("Enter user name : ");
        String user = sc.nextLine();
        System.out.print("Enter password : ");
        String pass = sc.nextLine();
        if (user.equals(username) && pass.equals(password)){
            System.out.println("Login successfull!!");
        }else{
            System.out.println("Invalid credentials!!!");
        }
    }
}