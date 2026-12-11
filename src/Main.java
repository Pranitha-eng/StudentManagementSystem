
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        while (true) {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            if (choice == 1) {

                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Age: ");
                int age = Integer.parseInt(sc.nextLine());

                System.out.print("Enter Gender: ");
                String gender = sc.nextLine();

                System.out.print("Enter Department: ");
                String department = sc.nextLine();

                System.out.print("Enter Email: ");
                String email = sc.nextLine();

                System.out.print("Enter Marks: ");
                double marks = Double.parseDouble(sc.nextLine());

                System.out.print("Enter Grade: ");
                String grade = sc.nextLine();

                Student student = new Student(
                    name, age, gender, department, email, marks, grade
                );

                dao.addStudent(student);

            } else if (choice == 2) {

                dao.viewAllStudents();

            } else if (choice == 3) {

                System.out.print("Enter Student ID: ");
                int id = Integer.parseInt(sc.nextLine());

                dao.searchStudent(id);

            } else if (choice == 4) {

                System.out.print("Enter Student ID to Update: ");
                int id = Integer.parseInt(sc.nextLine());

                System.out.print("Enter New Email: ");
                String email = sc.nextLine();

                System.out.print("Enter New Marks: ");
                double marks = Double.parseDouble(sc.nextLine());

                System.out.print("Enter New Grade: ");
                String grade = sc.nextLine();

                dao.updateStudent(id, email, marks, grade);

            } else if (choice == 5) {

                System.out.print("Enter Student ID to Delete: ");
                int id = Integer.parseInt(sc.nextLine());

                dao.deleteStudent(id);

            } else if (choice == 6) {

                System.out.println("Thank you for using Student Management System!");
                break;

            } else {

                System.out.println("Invalid choice! Please try again.");

            }
        }

        sc.close();
    }
}
