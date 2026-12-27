public class Largest_element{
    public static void main(String[] args) {
     int[] numbers = {10, 30, 50, 20, 40};
     int max = 0;
     for (int num : numbers){
        if(num > max){
            max = num;
        }
    }
    System.err.print("The largest element in the array is: " + max);   
    }
}