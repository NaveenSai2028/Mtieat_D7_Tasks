import java.sql.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PatientDAO dao = new PatientDAO();
        int choice;

        do {
            System.out.println("\n=== Hospital Patient Management ===");
            System.out.println("1. Register Patient");
            System.out.println("2. Display All Patients");
            System.out.println("3. Search Patient by ID");
            System.out.println("4. Update Doctor Assignment");
            System.out.println("5. Delete Patient Record");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Patient ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Patient Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Age: ");
                    int age = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Disease: ");
                    String disease = scanner.nextLine();

                    System.out.print("Enter Doctor Name: ");
                    String doctorName = scanner.nextLine();

                    System.out.print("Enter Consultation Fee: ");
                    double fee = scanner.nextDouble();
                    scanner.nextLine();

                    Doctor doctor = new Doctor(1, doctorName, 40, "General", fee);
                    doctor.displayDetails();

                    Patient patient = new Patient(id, name, age, disease, doctor.getName(), doctor.getConsultationFee());
                    dao.registerPatient(patient);
                    break;

                case 2:
                    List<Patient> patients = dao.getAllPatients();
                    if (patients.isEmpty()) {
                        System.out.println("No patient records found.");
                    } else {
                        for (Patient p : patients) {
                            p.displayDetails();
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Patient ID to search: ");
                    int searchId = scanner.nextInt();
                    scanner.nextLine();

                    Patient found = dao.searchPatientById(searchId);
                    if (found != null) {
                        found.displayDetails();
                    } else {
                        System.out.println("Patient not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Patient ID to update doctor: ");
                    int updId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter New Doctor Name: ");
                    String newDoc = scanner.nextLine();

                    System.out.print("Enter New Consultation Fee: ");
                    double newFee = scanner.nextDouble();
                    scanner.nextLine();

                    dao.updateDoctorAssignment(updId, newDoc, newFee);
                    break;

                case 5:
                    System.out.print("Enter Patient ID to delete: ");
                    int delId = scanner.nextInt();
                    scanner.nextLine();
                    dao.deletePatient(delId);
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
}
