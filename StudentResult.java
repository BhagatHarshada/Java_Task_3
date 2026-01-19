import java.util.Scanner;

public class StudentResult {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        char choice = 'y'; // ⭐ FIX

        do {
            System.out.println("Enter student marks (0 to 100):");
            int marks = sc.nextInt();

            if (marks < 0 || marks > 100) {
                System.out.println("Invalid marks!");
                continue;
            }

            String grade;

            if (marks >= 90) {
                grade = "A";
            } else if (marks >= 75) {
                grade = "B";
            } else if (marks >= 60) {
                grade = "C";
            } else if (marks >= 40) {
                grade = "D";
            } else {
                grade = "Fail";
            }

            System.out.println("Marks: " + marks);
            System.out.println("Grade: " + grade);

            System.out.println("Do you want to enter another student? (y/n)");
            choice = sc.next().charAt(0);

        } while (choice == 'y' || choice == 'Y');

        sc.close();
        System.out.println("Program Ended");
    }
}
