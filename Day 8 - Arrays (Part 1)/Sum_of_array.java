public class Sum_of_array{
    public static void main (String args[]){
      int[] number = {10, 20, 30, 40, 50};
      int sum = 0;
      for(int num : number){
        sum += num;
      }  
      System.out.println(sum);
    }
}