import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final String DATA_FILE = "hospital.dat";
    private static Scanner sc = new Scanner(System.in);

    // galat input par crash na ho
    private static int readInt(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please number likho.");
            }
        }
    }

    private static double readDouble(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please number likho.");
            }
        }
    }

    private static String readText(String message) {
        System.out.print(message);
        return sc.nextLine().trim();
    }

    private static <T> void printList(List<T> list) {
        if (list.isEmpty()) {
            System.out.println("Kuch nahi mila.");
            return;
        }
        for (T item : list) {
            System.out.println(item);
        }
    }

    private static void showMenu() {
        System.out.println("\n========== HOSPITAL MANAGEMENT ==========");
        System.out.println("1.  Add doctor");
        System.out.println("2.  Add patient");
        System.out.println("3.  Show doctors");
        System.out.println("4.  Show patients");
        System.out.println("5.  Search doctor by specialization");
        System.out.println("6.  Book appointment");
        System.out.println("7.  Cancel appointment");
        System.out.println("8.  Complete appointment");
        System.out.println("9.  Show appointments");
        System.out.println("10. Total revenue");
        System.out.println("0.  Save and exit");
    }

    public static void main(String[] args) {
        Hospital hospital = FileStorage.load(DATA_FILE);
        int choice;

        do {
            showMenu();
            choice = readInt("Choice: ");

            try {
                switch (choice) {
                    case 1:
                        hospital.addDoctor(new Doctor(
                                readInt("Doctor ID: "), readText("Name: "), readInt("Age: "),
                                readText("Specialization: "), readDouble("Fee: ")));
                        System.out.println("Doctor add ho gaya.");
                        break;
                    case 2:
                        hospital.addPatient(new Patient(
                                readInt("Patient ID: "), readText("Name: "), readInt("Age: "),
                                readText("Disease: ")));
                        System.out.println("Patient add ho gaya.");
                        break;
                    case 3:
                        printList(hospital.getAllDoctors());
                        break;
                    case 4:
                        printList(hospital.getAllPatients());
                        break;
                    case 5:
                        printList(hospital.searchDoctorsBySpecialization(readText("Specialization: ")));
                        break;
                    case 6:
                        Appointment a = hospital.bookAppointment(
                                readInt("Doctor ID: "), readInt("Patient ID: "),
                                readText("Date (YYYY-MM-DD): "));
                        System.out.println("Booked: " + a);
                        break;
                    case 7:
                        hospital.cancelAppointment(readInt("Appointment ID: "));
                        System.out.println("Appointment cancel ho gayi.");
                        break;
                    case 8:
                        hospital.completeAppointment(readInt("Appointment ID: "));
                        System.out.println("Appointment complete ho gayi.");
                        break;
                    case 9:
                        printList(hospital.getAllAppointments());
                        break;
                    case 10:
                        System.out.println("Total revenue: " + hospital.totalRevenue());
                        break;
                    case 0:
                        break;
                    default:
                        System.out.println("Galat choice.");
                }
            } catch (HospitalException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (choice != 0);

        try {
            FileStorage.save(hospital, DATA_FILE);
            System.out.println("Data save ho gaya. Allah hafiz!");
        } catch (IOException e) {
            System.out.println("Data save nahi hua: " + e.getMessage());
        }
        sc.close();
    }
}