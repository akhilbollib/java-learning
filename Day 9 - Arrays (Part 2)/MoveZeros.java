public class MoveZeros {
    public static void main(String[] args) {
        int arr[] = {0, 1, 0, 3, 12};
        int k = 0;
        for (int num  : arr) {
         if (num != 0){
            arr[k] = num;
            k++;
         }               
        }
        while (k < arr.length){
            arr[k] = 0;
            k++;
        }
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}