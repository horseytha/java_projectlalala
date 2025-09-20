import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;
import services.ClinicService;

public class Main {
    private static ClinicService clinicService = new ClinicService();
    private static Scanner scanner = new Scanner(System.in);
    private static DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public static void main(String[] args) {
        System.out.println("Welcome to Veterinary Clinic Management System");

        while (true) {
            showMenu();
            int choice = getIntInput("Choose an option: ");
            switch (choice) {
                case 1 -> manageClients();
                case 2 -> managePets();
                case 3 -> manageAppointments();
                case 4 -> manageTreatments();
                case 5 -> manageBills();
                case 6 -> manageStaff();
                case 7 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n=== Main Menu ===");
        System.out.println("1. Manage Clients");
        System.out.println("2. Manage Pets");
        System.out.println("3. Manage Appointments");
        System.out.println("4. Manage Treatments");
        System.out.println("5. Manage Bills");
        System.out.println("6. Manage Staff");
        System.out.println("7. Exit");
    }

    private static void manageClients() {
        System.out.println("\n=== Client Management ===");
        System.out.println("1. Add Client");
        System.out.println("2. View All Clients");
        int choice = getIntInput("Choose: ");
        switch (choice) {
            case 1 -> {
                String name = getStringInput("Name: ");
                String phone = getStringInput("Phone: ");
                String email = getStringInput("Email: ");
                clinicService.addClient(name, phone, email);
            }
            case 2 -> {
                List<entities.Client> clients = clinicService.getAllClients();
                clients.forEach(System.out::println);
            }
        }
    }

    private static void managePets() {
        System.out.println("\n=== Pet Management ===");
        System.out.println("1. Add Pet");
        System.out.println("2. View Pets by Client");
        int choice = getIntInput("Choose: ");
        switch (choice) {
            case 1 -> {
                int clientId = getIntInput("Client ID: ");
                String name = getStringInput("Pet Name: ");
                String species = getStringInput("Species: ");
                String breed = getStringInput("Breed: ");
                LocalDate birthDate = LocalDate.parse(getStringInput("Birth Date (yyyy-MM-dd): "), dateFormatter);
                clinicService.addPet(clientId, name, species, breed, birthDate);
            }
            case 2 -> {
                int clientId = getIntInput("Client ID: ");
                List<entities.Pet> pets = clinicService.getPetsByClientId(clientId);
                pets.forEach(System.out::println);
            }
        }
    }

    private static void manageAppointments() {
        System.out.println("\n=== Appointment Management ===");
        System.out.println("1. Schedule Appointment");
        System.out.println("2. View All Appointments");
        int choice = getIntInput("Choose: ");
        switch (choice) {
            case 1 -> {
                int petId = getIntInput("Pet ID: ");
                int clientId = getIntInput("Client ID: ");
                int staffId = getIntInput("Staff ID: ");
                LocalDateTime dateTime = LocalDateTime.parse(getStringInput("DateTime (yyyy-MM-dd HH:mm): "), dateTimeFormatter);
                String reason = getStringInput("Reason: ");
                clinicService.scheduleAppointment(petId, clientId, staffId, dateTime, reason);
            }
            case 2 -> {
                List<entities.Appointment> appointments = clinicService.getAllAppointments();
                appointments.forEach(System.out::println);
            }
        }
    }

    private static void manageTreatments() {
        System.out.println("\n=== Treatment Management ===");
        System.out.println("1. Add Treatment");
        System.out.println("2. View Treatments by Pet");
        int choice = getIntInput("Choose: ");
        switch (choice) {
            case 1 -> {
                int petId = getIntInput("Pet ID: ");
                String desc = getStringInput("Description: ");
                LocalDate date = LocalDate.parse(getStringInput("Date (yyyy-MM-dd): "), dateFormatter);
                double cost = getDoubleInput("Cost: ");
                clinicService.addTreatment(petId, desc, date, cost);
            }
            case 2 -> {
                int petId = getIntInput("Pet ID: ");
                List<entities.Treatment> treatments = clinicService.getTreatmentsByPetId(petId);
                treatments.forEach(System.out::println);
            }
        }
    }

    private static void manageBills() {
        System.out.println("\n=== Bill Management ===");
        System.out.println("1. Generate Bill");
        System.out.println("2. View Bills by Client");
        int choice = getIntInput("Choose: ");
        switch (choice) {
            case 1 -> {
                int clientId = getIntInput("Client ID: ");
                // For simplicity, assume treatment IDs are entered as comma-separated
                String idsStr = getStringInput("Treatment IDs (comma-separated): ");
                List<Integer> ids = List.of(idsStr.split(",")).stream().map(Integer::parseInt).toList();
                clinicService.generateBill(clientId, ids);
            }
            case 2 -> {
                int clientId = getIntInput("Client ID: ");
                List<entities.Bill> bills = clinicService.getBillsByClientId(clientId);
                bills.forEach(System.out::println);
            }
        }
    }

    private static void manageStaff() {
        System.out.println("\n=== Staff Management ===");
        System.out.println("1. Add Staff");
        System.out.println("2. View All Staff");
        int choice = getIntInput("Choose: ");
        switch (choice) {
            case 1 -> {
                String name = getStringInput("Name: ");
                String role = getStringInput("Role: ");
                String phone = getStringInput("Phone: ");
                String email = getStringInput("Email: ");
                clinicService.addStaff(name, role, phone, email);
            }
            case 2 -> {
                List<entities.Staff> staff = clinicService.getAllStaff();
                staff.forEach(System.out::println);
            }
        }
    }

    private static int getIntInput(String prompt) {
        System.out.print(prompt);
        return Integer.parseInt(scanner.nextLine().trim());
    }

    private static double getDoubleInput(String prompt) {
        System.out.print(prompt);
        return Double.parseDouble(scanner.nextLine().trim());
    }

    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
}
