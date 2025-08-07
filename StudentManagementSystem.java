import java.util.Scanner;

public class StudentManagementSystem {
    private Student[] students = new Student[100]; // array to hold students
    private int count = 0; // number of students

    public void addStudent(int id, String name, double marks) {
        students[count++] = new Student(id, name, marks);
        System.out.println("Student added successfully.");
    }

    public void viewStudents() {
        if (count == 0) {
            System.out.println("No students to display.");
            return;
        }
        for (int i = 0; i < count; i++) {
            Student s = students[i];
            System.out.println("ID: " + s.getId() + " | Name: " + s.getName() +
                    " | Marks: " + s.getMarks() + " | Grade: " + s.getGrade());
        }
    }

    public void updateStudent(int id, double newMarks) {
        for (int i = 0; i < count; i++) {
            if (students[i].getId() == id) {
                students[i].setMarks(newMarks);
                System.out.println("Marks updated.");
                return;
            }
        }
        System.out.println("Student not found.");
    }

    public void deleteStudent(int id) {
        for (int i = 0; i < count; i++) {
            if (students[i].getId() == id) {
                // shift students left to remove the one at index i
                for (int j = i; j < count - 1; j++) {
                    students[j] = students[j + 1];
                }
                students[--count] = null; // decrease count and remove last
                System.out.println("Student deleted.");
                return;
            }
        }
        System.out.println("Student not found.");
    }
}
