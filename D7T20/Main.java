import dao.StudentDAO;
import model.Student;
import model.StudentMarks;
import java.sql.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        ArrayList<Student> studentList = dao.fetchAllStudents();
        ArrayList<StudentMarks> marksList = dao.fetchAllMarks();
        HashSet<String> departments = new HashSet<>();
        HashMap<Integer, String> studentMap = new HashMap<>();
        TreeSet<Integer> sortedMarks = new TreeSet<>();

        syncCollections(studentList, marksList, departments, studentMap, sortedMarks);

        int choice;
        do {
            System.out.println("\n=== Complete Student Academic Management ===");
            System.out.println("1. Add Student");
            System.out.println("2. Add Student Marks");
            System.out.println("3. Display All Students (ArrayList)");
            System.out.println("4. Search Student by ID (HashMap)");
            System.out.println("5. Display Unique Departments (HashSet)");
            System.out.println("6. Display Unique Sorted Marks (TreeSet)");
            System.out.println("7. Calculate Average Marks");
            System.out.println("8. Display Students Scored Above 80");
            System.out.println("9. Update Student Marks");
            System.out.println("10. Delete Student Record");
            System.out.println("11. Generate Complete Student Academic Report");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Student ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Department: ");
                    String dept = scanner.nextLine();

                    System.out.print("Enter Age: ");
                    int age = scanner.nextInt();
                    scanner.nextLine();

                    Student newStudent = new Student(id, name, dept, age);
                    if (dao.insertStudent(newStudent)) {
                        studentList.add(newStudent);
                        syncCollections(studentList, marksList, departments, studentMap, sortedMarks);
                        System.out.println("Student added and collections updated!");
                    }
                    break;

                case 2:
                    System.out.print("Enter Mark ID: ");
                    int markId = scanner.nextInt();

                    System.out.print("Enter Student ID: ");
                    int mStudId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Subject: ");
                    String subject = scanner.nextLine();

                    System.out.print("Enter Marks: ");
                    int score = scanner.nextInt();
                    scanner.nextLine();

                    StudentMarks sm = new StudentMarks(markId, mStudId, subject, score);
                    if (dao.insertMarks(sm)) {
                        marksList.add(sm);
                        syncCollections(studentList, marksList, departments, studentMap, sortedMarks);
                        System.out.println("Marks added and collections updated!");
                    }
                    break;

                case 3:
                    if (studentList.isEmpty()) {
                        System.out.println("No students found.");
                    } else {
                        for (Student s : studentList) {
                            System.out.println(
                                "ID: " + s.getStudentId() +
                                " | Name: " + s.getStudentName() +
                                " | Department: " + s.getDepartment() +
                                " | Age: " + s.getAge()
                            );
                        }
                    }
                    break;

                case 4:
                    System.out.print("Enter Student ID to search: ");
                    int searchId = scanner.nextInt();
                    scanner.nextLine();

                    if (studentMap.containsKey(searchId)) {
                        System.out.println("Student Found -> ID: " + searchId + " | Name: " + studentMap.get(searchId));
                    } else {
                        System.out.println("Student ID not found.");
                    }
                    break;

                case 5:
                    System.out.println("Unique Departments: " + departments);
                    break;

                case 6:
                    System.out.println("Unique Sorted Marks (Ascending): " + sortedMarks);
                    break;

                case 7:
                    if (marksList.isEmpty()) {
                        System.out.println("No marks available to calculate average.");
                    } else {
                        int sum = 0;
                        for (StudentMarks m : marksList) {
                            sum += m.getMarks();
                        }
                        double avg = (double) sum / marksList.size();
                        System.out.println("Average Marks: " + String.format("%.2f", avg));
                    }
                    break;

                case 8:
                    System.out.println("\n--- Students Who Scored Above 80 ---");
                    boolean anyAbove80 = false;
                    for (StudentMarks m : marksList) {
                        if (m.getMarks() > 80) {
                            String sName = studentMap.getOrDefault(m.getStudentId(), "Unknown");
                            System.out.println(
                                "Student ID: " + m.getStudentId() +
                                " | Name: " + sName +
                                " | Subject: " + m.getSubject() +
                                " | Marks: " + m.getMarks()
                            );
                            anyAbove80 = true;
                        }
                    }
                    if (!anyAbove80) {
                        System.out.println("No students scored above 80.");
                    }
                    break;

                case 9:
                    System.out.print("Enter Mark ID to update: ");
                    int updMarkId = scanner.nextInt();

                    System.out.print("Enter New Marks: ");
                    int newMarks = scanner.nextInt();
                    scanner.nextLine();

                    if (dao.updateMarks(updMarkId, newMarks)) {
                        for (StudentMarks m : marksList) {
                            if (m.getMarkId() == updMarkId) {
                                m.setMarks(newMarks);
                                break;
                            }
                        }
                        syncCollections(studentList, marksList, departments, studentMap, sortedMarks);
                        System.out.println("Marks updated in MySQL and collections!");
                    } else {
                        System.out.println("Mark ID not found.");
                    }
                    break;

                case 10:
                    System.out.print("Enter Student ID to delete: ");
                    int delId = scanner.nextInt();
                    scanner.nextLine();

                    if (dao.deleteStudent(delId)) {
                        Iterator<Student> sIt = studentList.iterator();
                        while (sIt.hasNext()) {
                            if (sIt.next().getStudentId() == delId) {
                                sIt.remove();
                                break;
                            }
                        }
                        Iterator<StudentMarks> mIt = marksList.iterator();
                        while (mIt.hasNext()) {
                            if (mIt.next().getStudentId() == delId) {
                                mIt.remove();
                            }
                        }
                        syncCollections(studentList, marksList, departments, studentMap, sortedMarks);
                        System.out.println("Student deleted from MySQL and removed from all collections!");
                    } else {
                        System.out.println("Student ID not found.");
                    }
                    break;

                case 11:
                    System.out.println("\n================ COMPLETE STUDENT ACADEMIC REPORT ================");
                    System.out.println("Total Students: " + studentList.size());
                    System.out.println("Departments: " + departments);
                    System.out.println("Sorted Unique Marks: " + sortedMarks);
                    System.out.println("------------------------------------------------------------------");
                    for (Student s : studentList) {
                        System.out.println(
                            "ID: " + s.getStudentId() +
                            " | Name: " + s.getStudentName() +
                            " | Dept: " + s.getDepartment() +
                            " | Age: " + s.getAge()
                        );
                        boolean hasMarks = false;
                        for (StudentMarks m : marksList) {
                            if (m.getStudentId() == s.getStudentId()) {
                                System.out.println("   -> Mark ID: " + m.getMarkId() + " | Subject: " + m.getSubject() + " | Marks: " + m.getMarks());
                                hasMarks = true;
                            }
                        }
                        if (!hasMarks) {
                            System.out.println("   -> No marks recorded.");
                        }
                    }
                    System.out.println("==================================================================");
                    break;

                case 0:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 0);

        scanner.close();
    }

    private static void syncCollections(
        ArrayList<Student> studentList,
        ArrayList<StudentMarks> marksList,
        HashSet<String> departments,
        HashMap<Integer, String> studentMap,
        TreeSet<Integer> sortedMarks
    ) {
        departments.clear();
        studentMap.clear();
        sortedMarks.clear();

        for (Student s : studentList) {
            departments.add(s.getDepartment());
            studentMap.put(s.getStudentId(), s.getStudentName());
        }

        for (StudentMarks m : marksList) {
            sortedMarks.add(m.getMarks());
        }
    }
}
