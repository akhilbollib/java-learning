import java.util.*;
public class Search{
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        int numbers[] = {10, 45, 68, 13, 63};
        boolean isFound = false;
        System.out.println("The array elements are: ");
        for (int num : numbers){
            System.out.println(num + " ");
        }
        System.out.print("Enter element to search: ");
        int search = sc.nextInt();
        for (int i = 0; i < numbers.length; i++){
            if ( search == numbers[i]){
                System.out.println("Element found at index: " + i);
                isFound = true;
                break;
            }
        }
        if (!isFound){
            System.out.println("Element not found in the array");
        }
    }
}