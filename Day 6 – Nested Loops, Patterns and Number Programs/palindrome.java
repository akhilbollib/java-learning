public class palindrome{
    public static void main (String args[]){
        int number = 123321;
        int original = number;
        int reverse = 0;
        while (number > 0){
            int digit = number % 10;
            reverse = reverse * 10 + digit;
            number /= 10;
        }
        if (original == reverse)
        System.out.println("palindrome");
        else
        System.out.println("not a palindrome");
    }
}