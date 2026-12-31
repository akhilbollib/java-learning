public class Occurence {
    public static void main(String[] args) {
        int[] arr = {10, 20, 10, 30, 10, 40};
        int target = 10;
        int occurence = 0;
        for (int num : arr) {
            if (num == target) {
                occurence++;
            }
        }
       System.out.print(target + " has occured " + occurence + " times in the array");
    }
}