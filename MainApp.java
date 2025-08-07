import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        StudentManagementSystem sms = new StudentManagementSystem();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Add student");
            System.out.println("2. View students");
            System.out.println("3. Update student");
            System.out.println("4. Delete student");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                sc.nextLine(); // consume newline
                System.out.print("Enter Name: ");
                String name = sc.nextLine();
                System.out.print("Enter Marks: ");
                double marks = sc.nextDouble();
                sms.addStudent(id, name, marks);
            } else if (choice == 2) {
                sms.viewStudents();
            } else if (choice == 3) {
                System.out.print("Enter ID to update: ");
                int id = sc.nextInt();
                System.out.print("Enter new Marks: ");
                double newMarks = sc.nextDouble();
                sms.updateStudent(id, newMarks);
            } else if (choice == 4) {
                System.out.print("Enter ID to delete: ");
                int id = sc.nextInt();
                sms.deleteStudent(id);
            } else if (choice == 5) {
                System.out.println("Exit. Bye!");
                break;
            } else {
                System.out.println("Invalid choice, try again.");
            }
        }
        sc.close();
    }
}
