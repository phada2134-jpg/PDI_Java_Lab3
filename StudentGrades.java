package Lab3;

import java.util.Scanner;

public class StudentGrades {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine(); // clear buffer

        // Loop for each student
        for (int i = 1; i <= n; i++) {

            System.out.println("\n--- Student " + i + " ---");

            System.out.print("Enter Student ID: ");
            String id = sc.nextLine();

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            int total = 0;
            int[] marks = new int[5];

            // Input marks of 5 subjects
            for (int j = 0; j < 5; j++) {
                System.out.print("Enter mark of subject " + (j + 1) + ": ");
                marks[j] = sc.nextInt();
                total += marks[j];
            }
            sc.nextLine(); // clear buffer

            // Calculate average
            double average = total / 5.0;

            // Determine grade
            String grade;
            if (average >= 90) {
                grade = "A";
            } else if (average >= 75) {
                grade = "B";
            } else if (average >= 50) {
                grade = "C";
            } else {
                grade = "F";
            }

            // Output result
            System.out.println("\n--- Student Result ---");
            System.out.println("ID: " + id);
            System.out.println("Name: " + name);
            System.out.println("Total Marks: " + total);
            System.out.println("Average: " + average);
            System.out.println("Grade: " + grade);
        }

        sc.close();
    }
}

