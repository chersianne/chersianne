/*
Student Name: Chris Anne Ramos
Course: BS Information Technology
Activity: Midterm Task 3
Exercise: Java Methods
Description: This program is a modified version of StudentGradeMan. It uses the
studInfo method to accept the student's number, name, course, and year level,
and the getEquiv method to convert the average grade into a letter or numeric
grade using switch and ladderized if statements.
*/

import java.util.Scanner;
public class StudentGradeMan {

    // Method to calculate the average of three grades
    public static double getAverage(int Grade1, int Grade2, int Grade3) {
        return (Grade1 + Grade2 + Grade3) / 3.0;
    }
    // Method to determine the remark based on the average
    public static String getRemark(double remarks) {
        if (remarks >= 60) {
            return "Passed";
        } else {
            return "Failed";
        }
    }
    // Method to display the average and remarks
    public static void displayResult(double average, String remarks) {
        System.out.printf("Average is\t\t: %.2f%n", average);
        System.out.println("Remarks\t\t\t: " + remarks);
    }
    // Method to display student information
    public static void studInfo(String stuNum, String stuName, String course, String yearLevel) {
        System.out.println("Student Details: " + stuNum + " " + course + " " + yearLevel);
        System.out.println("Full Name: " + stuName);
    }
    // Method to return the equivalent letter or numeric grade based on the average and choice
    public static String getEquiv(double ave, char choice) {
        switch (choice) {
            case 'L': case 'l':
                if (ave >= 90) {
                    return "A";
                } else if (ave >= 83) {
                    return "B";
                } else if (ave >= 75) {
                    return "C";
                } else if (ave >= 60) {
                    return "D";
                } else {
                    return "F";
                }
            case 'N': case 'n':
                if (ave >= 96) {
                    return "4.00";
                } else if (ave >= 90) {
                    return "3.50";
                } else if (ave >= 84) {
                    return "3.00";
                } else if (ave >= 77) {
                    return "2.50";
                } else if (ave >= 70) {
                    return "2.00";
                } else {
                    return "1.00";
                }
            default:
                return "Invalid choice";
        }
    }
    // Main method to run the program
    public static void main(String[] args) {
        try (Scanner in = new Scanner(System.in)) {

        System.out.println("------------------------------------------------");
        System.out.println("Sample Output: ");
        System.out.println("------------------------------------------------");

        System.out.print("Student Number\t\t: ");
        String stuNum = in.nextLine();
        System.out.print("Student Name\t\t: ");
        String stuName = in.nextLine();
        System.out.print("Course\t\t\t: ");
        String course = in.nextLine();
        System.out.print("Year Level\t\t: ");
        String yearLevel = in.nextLine();
        System.out.println("------------------------------------------------");

        System.out.println("Enter Grades:");
        System.out.print("Grade 1\t\t\t: ");
        int Grade1 = in.nextInt();
        System.out.print("Grade 2\t\t\t: ");
        int Grade2 = in.nextInt();
        System.out.print("Grade 3\t\t\t: ");
        int Grade3 = in.nextInt();
        double average = getAverage(Grade1, Grade2, Grade3);
        System.out.println("------------------------------------------------");

        System.out.print("Display Letter Grade or Numeric Grade [L/N]? ");
        char choice = in.next().charAt(0);
        System.out.println();
        System.out.println("------------------------------------------------");

        studInfo(stuNum, stuName, course, yearLevel);
        System.out.println("------------------------------------------------");

        String remarks = getRemark(average);
        displayResult(average, remarks);

        String equivalent = getEquiv(average, choice);
        if (choice == 'N' || choice == 'n') {
            System.out.println("Numeric Grade is\t: " + equivalent);
        } else {
            System.out.println("Letter Grade is\t\t: " + equivalent);
        }
        }
    }
}
