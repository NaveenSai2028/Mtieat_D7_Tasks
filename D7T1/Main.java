import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        System.out.print("Enter Student ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Age: ");
        int age = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Department: ");
        String dept = scanner.nextLine();

        System.out.print("Enter Email: ");
        String email = scanner.nextLine();

        Student student = new Student(id, name, age, dept, email);
        dao.insertStudent(student);

        System.out.println("\n--- All Students ---");
        List<Student> list = dao.getAllStudents();
        for (Student s : list) {
            System.out.println(
                " ID: " + s.getStudentId() +
                " | Name: " + s.getStudentName() +
                " | Age: " + s.getAge() +
                " | Dept: " + s.getDepartment() +
                " | Email: " + s.getEmail()
            );
        }

        scanner.close();
    }
}