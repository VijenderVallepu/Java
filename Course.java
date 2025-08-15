import java.util.Scanner;

class Course {
    private String courseName;
    private int numberOfStudents;
    private int[] rollNumberArray;
    private String[] nameArray;
    private int[] marksArray;

    // Constructor to initialize the Course object
    public Course(String courseName, int numberOfStudents) {
        this.courseName = courseName;
        this.numberOfStudents = numberOfStudents;
        rollNumberArray = new int[numberOfStudents];
        nameArray = new String[numberOfStudents];
        marksArray = new int[numberOfStudents];
    }

    // Method to populate student information
    public void addStudent(int rollNumber, String name, int marks) {
        rollNumberArray[numberOfStudents] = rollNumber;
        nameArray[numberOfStudents] = name;
        marksArray[numberOfStudents] = marks;
        numberOfStudents++;
    }

    // Method to search for a student by roll number
    public void searchByRollNumber(int rollNumber) {
        boolean found = false;
        for (int i = 0; i < numberOfStudents; i++) {
            if (rollNumberArray[i] == rollNumber) {
                found = true;
                System.out.println("Roll Number: " + rollNumber + ", Name: " + nameArray[i] +
                                   ", Marks: " + marksArray[i]);
                break;
            }
        }
        if (!found) {
            System.out.println("Record Does Not Exist");
        }
    }
}

// Main class to test the Course class
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input course name and number of students
        String courseName = scanner.nextLine();
        int numberOfStudents = scanner.nextInt();
        scanner.nextLine(); // Consume newline after int input

        // Create Course object
        Course course = new Course(courseName, numberOfStudents);

        // Input student details
        for (int i = 0; i < numberOfStudents; i++) {
            int rollNumber = scanner.nextInt();
            String name = scanner.next();
            int marks = scanner.nextInt();
            scanner.nextLine(); // Consume newline after int input

            course.addStudent(rollNumber, name, marks);
        }

        // Input roll number to search
        int searchRollNumber = scanner.nextInt();
        scanner.close();

        // Search and display student details
        course.searchByRollNumber(searchRollNumber);
    }
}
