import java.util.Scanner;

public class StudentGradeCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=========================================");
        System.out.println("      STUDENT GRADE CALCULATOR");
        System.out.println("=========================================");

        // Number of subjects
        System.out.print("Enter the number of subjects: ");
        int subjects = sc.nextInt();

        int totalMarks = 0;

        // Input marks for each subject
        for (int i = 1; i <= subjects; i++) {

            int marks;

            while (true) {
                System.out.print("Enter marks for Subject " + i + " (0-100): ");
                marks = sc.nextInt();

                if (marks >= 0 && marks <= 100) {
                    break;
                } else {
                    System.out.println("Invalid Marks! Please enter marks between 0 and 100.");
                }
            }

            totalMarks += marks;
        }

        // Calculate Percentage
        double percentage = (double) totalMarks / subjects;

        // Grade Calculation
        String grade;

        if (percentage >= 90) {
            grade = "A+";
        } else if (percentage >= 80) {
            grade = "A";
        } else if (percentage >= 70) {
            grade = "B";
        } else if (percentage >= 60) {
            grade = "C";
        } else if (percentage >= 50) {
            grade = "D";
        } else {
            grade = "F";
        }

        // Display Result
        System.out.println("\n=========================================");
        System.out.println("           RESULT");
        System.out.println("=========================================");
        System.out.println("Total Subjects     : " + subjects);
        System.out.println("Total Marks        : " + totalMarks);
        System.out.printf("Average Percentage : %.2f%%\n", percentage);
        System.out.println("Grade              : " + grade);

        if (grade.equals("F")) {
            System.out.println("Status             : Fail");
        } else {
            System.out.println("Status             : Pass");
        }

        System.out.println("=========================================");

        sc.close();
    }
}