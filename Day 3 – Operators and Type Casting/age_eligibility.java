import java.util.*;
public class age_eligibility{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your age : ");
        int age = sc.nextInt();
        sc.nextLine();
        System.err.print("Are you a citizen (true/false)");
        boolean citizen = sc.nextBoolean();
        if(age>=18 && citizen){
            System.err.println("You are eligible to vote");
        }
        else{
            System.err.println("You are not eligible to vote");
        }
        sc.close();
    }
}