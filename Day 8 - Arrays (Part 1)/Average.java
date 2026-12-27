public class Average{
    public static void main(String[] args) {
        int[] numbers = {19, 20, 91, 37, 42};
        int average = 0;
        for (int num : numbers){
            System.out.println(num + " ");
        }
        for (int i = 0; i < numbers.length; i++){
            average += numbers[i];
        }
        System.out.println("The average of the array elements is: " + (average/numbers.length));
    }
}