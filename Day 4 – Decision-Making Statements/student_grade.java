import java.util.*;
public class student_grade{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter marks: ");
        int marks = sc.nextInt();
        if (marks > 0 && marks <= 100){
            if(marks < 100 && marks >= 90){
                System.out.println("You are passed with A grade");
            }
            if(marks < 89 && marks >= 75){
                System.out.println("You are passed with B grade");
            }
            if(marks < 74 && marks >= 60){
                System.out.println("You are passed with C grade");
            }
            if(marks < 59 && marks >= 35){
                System.out.println("You are passed with D grade");
            }
            if(marks < 35 && marks >= 0){
                System.out.println("You are failed");
            }
            else if (marks > 100 && marks < 0){
                System.out.println("Enter valid marks");
            }
        }
        sc.close();
    }
}