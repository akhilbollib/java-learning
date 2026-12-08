import java.util.*;
public class guess_game{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int secretnum = 7;
        int guess = 0;
        while (guess != secretnum){
            System.out.print("Guess the number : ");
            guess = sc.nextInt();
            if (guess > secretnum)
            System.out.println("Too High!!");
            else if (guess < secretnum)
            System.out.println("Too low!!");
            else
            System.out.println("Correct guess!!!");
        }
        sc.close();
    }
}