import java.util.Scanner;

// Class to store student details
class StudentRecord {
    private String studentID;
    private String name;
    private String course;

    // Constructor
    public StudentRecord(String studentID, String name, String course) {
        this.studentID = studentID;
        this.name = name;
        this.course = course;
    }

    // Method to display student details
    public void displayInfo() {
        System.out.println("\n--- Student Details ---");
        System.out.println("Student ID: " + studentID);
        System.out.println("Name: " + name);
        System.out.println("Course: " + course);
    }
}

// Main application class
public class StudentApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt user for student details
        System.out.print("Enter Student ID: ");
        String studentID = input.nextLine();

        System.out.print("Enter Name: ");
        String name = input.nextLine();

        System.out.print("Enter Course: ");
        String course = input.nextLine();

        // Create a StudentRecord object
        StudentRecord student = new StudentRecord(studentID, name, course);

        // Display the student details
        student.displayInfo();

        input.close();
    }
}
