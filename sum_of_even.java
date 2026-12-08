public class sum_of_even{
    public static void main(String[] args) {
        int sum = 0;
        for ( int i = 2; i <= 100; i+=2){
            sum += i;
        }
        System.out.println("Sum of even digits from 2 to 100 is : " + sum);
    }
}