import java.util.*;

public class grade_calculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter subject 1 marks: ");
        int mark1 = sc.nextInt();

        System.out.print("Enter subject 2 marks: ");
        int mark2 = sc.nextInt();

        System.out.print("Enter subject 3 marks: ");
        int mark3 = sc.nextInt();

        int total = mark1 + mark2 + mark3;

        double average = total / 3.0;

        boolean passed =
                mark1 >= 35 &&
                mark2 >= 35 &&
                mark3 >= 35;

        System.out.println("Total marks: " + total);
        System.out.println("Average: " + average);
        System.out.println("Passed: " + passed);

        sc.close();
    }
}