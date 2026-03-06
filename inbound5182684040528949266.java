import java.util.ArrayList;
import java.util.Scanner;

// Student class
class Student {
    String name;
    String id;
    double[] grades = new double[3];
    double average;
    String remark;
}

// Main class
public class StudentGradeSystem {

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\nSTUDENT GRADE MANAGEMENT SYSTEM");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    displayStudents();
                    break;
                case 3:
                    System.out.println("Exiting program...");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 3);
    }

    static void addStudent() {
        Student s = new Student();

        System.out.print("Enter ID Number: ");
        s.id = sc.nextLine();

        System.out.print("Enter Name: ");
        s.name = sc.nextLine();

        for (int i = 0; i < 3; i++) {
            do {
                System.out.print("Enter grade for subject " + (i + 1) + ": ");
                s.grades[i] = sc.nextDouble();
                if (s.grades[i] < 0 || s.grades[i] > 100) {
                    System.out.println("Grade must be between 0 and 100.");
                }
            } while (s.grades[i] < 0 || s.grades[i] > 100);
        }
        sc.nextLine(); // clear buffer

        s.average = computeAverage(s.grades);
        s.remark = getRemark(s.average);

        students.add(s);
        System.out.println("Student added successfully!");
    }

    static double computeAverage(double[] grades) {
        double sum = 0;
        for (double g : grades) {
            sum += g;
        }
        return sum / grades.length;
    }

    static String getRemark(double avg) {
        if (avg >= 90) return "Excellent";
        else if (avg >= 80) return "Very Good";
        else if (avg >= 70) return "Good";
        else if (avg >= 60) return "Needs Improvement";
        else return "Fail";
    }

    static void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        System.out.println("\n-----------------------------------------------------");
        System.out.printf("%-10s %-18s %-10s %-15s%n",
                "ID", "Name", "Average", "Remark");
        System.out.println("-----------------------------------------------------");

        for (Student s : students) {
            System.out.printf("%-10s %-18s %-10.2f %-15s%n",
                    s.id, s.name, s.average, s.remark);
        }

        System.out.println("-----------------------------------------------------");
    }
}