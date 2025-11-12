import java.util.InputMismatchException;
import java.util.Scanner;

public class ResultManager {
    private Student[] students;
    private int count;
    private Scanner sc;

    public ResultManager(int size) {
        students = new Student[size];
        count = 0;
        sc = new Scanner(System.in);
    }

    public void addStudent() {
        try {
            System.out.print("Enter Roll Number: ");
            int roll = sc.nextInt();
            sc.nextLine(); // consume newline

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            int[] marks = new int[3];
            for (int i = 0; i < 3; i++) {
                System.out.print("Enter marks for subject " + (i + 1) + ": ");
                marks[i] = sc.nextInt();
            }

            Student s = new Student(roll, name, marks);
            s.validateMarks();                 
            students[count++] = s;
            System.out.println("Student added successfully. Returning to main menu...");
        } catch (InvalidMarksException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Error: Invalid input type. Please enter numbers where required.");
            sc.nextLine(); // clear bad input
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Student storage is full.");
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        }
    }

    public void showStudentDetails() {
        try {
            System.out.print("Enter Roll Number to search: ");
            int roll = sc.nextInt();
            boolean found = false;
            for (int i = 0; i < count; i++) {
                if (students[i].getRollNumber() == roll) {
                    students[i].displayResult();
                    found = true;
                    break;
                }
            }
            if (!found) {
                System.out.println("Student not found!");
            }
        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter a valid roll number.");
            sc.nextLine();
        }
    }

    public void mainMenu() {
        try {
            while (true) {
                System.out.println("\n===== Student Result Management System =====");
                System.out.println("1. Add Student");
                System.out.println("2. Show Student Details");
                System.out.println("3. Exit");
                System.out.print("Enter your choice: ");

                int choice = sc.nextInt();
                switch (choice) {
                    case 1: addStudent(); break;
                    case 2: showStudentDetails(); break;
                    case 3:
                        System.out.println("Exiting program. Thank you!");
                        return;
                    default:
                        System.out.println("Invalid choice! Please try again.");
                }
            }
        } finally {
            sc.close();
            System.out.println("Scanner closed. Program ended.");
        }
    }

    public static void main(String[] args) {
        ResultManager rm = new ResultManager(50); 
        rm.mainMenu();
    }
}
