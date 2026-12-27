public class Ascending{
    public static void main (String args[]){
        int a[] = {10, 20, 30, 40, 50};
        boolean Sorted = true;
        for (int i = 1; i < a.length; i++){
            if (a[i] < a[i - 1]){
                Sorted = false;
                break;
            }
        }
        if (Sorted){
           System.out.println("The array is in ascending order"); 
        }else{
            System.out.println("The array is not is ascending order");
        }
    }
}