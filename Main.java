
import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("---Grade Checker");
        System.out.println("Enter your grade IN A NUMBER PERCENTAGE: ");
        int grade = sc.nextInt();

        if (grade >= 90) {
            System.out.println("Your grade is an O");
        } else if (grade >= 80) {
            System.out.println("Your grade is A+");
        } else if (grade >= 70) {
            System.out.println("Your grade is A");
        } else if (grade >= 60) {
            System.out.println("Your grade is B");
        } else {
            System.out.println("C");
        }
    }
}
