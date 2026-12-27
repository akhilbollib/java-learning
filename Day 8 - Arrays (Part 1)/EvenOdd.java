public class EvenOdd{
    public static void main(String[] args) {
        int[] numbers = {10, 15, 30, 45, 50};
        int even = 0;
        int odd = 0;
        for (int num : numbers){
            if(num % 2 == 0){
                even++;
            }else{
                odd++;
            }
        }
        System.out.println("Even = " + even);
        System.out.println("Odd = " + odd);
    }
}