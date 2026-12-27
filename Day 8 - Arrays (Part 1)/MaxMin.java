public class MaxMin{
    public static void main (String args[]){
        int numbers[] = {10, 57, 69, 1, 23};
        int max = 0;
        int min = numbers[0];
        for (int num : numbers){
            if (num > max){
                max = num;
            }
            if (num < min){
                min = num;
            }
        }
        System.out.println("Max element is: " + max);
        System.out.println("Min element is: " + min);
    }
}