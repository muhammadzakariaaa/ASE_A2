
package controller;

import billing.DirectClientBilling;
import billing.InsuranceBilling;
import billing.IBillingImplementor;
import model.Client;
import model.ConsultationService;
import model.InsurancePolicy;
import model.Invoice;
import model.MedicalHistory;
import model.Prescription;
import model.Practitioner;
import model.SurgeryService;
import model.TreatmentCourse;
import service.LHMSystem;

import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final LHMSystem system = new LHMSystem();

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println(" LH MEDICAL COMPANY");
        System.out.println(" TREATMENT MANAGEMENT SYSTEM");
        System.out.println("======================================");

        boolean running = true;

        while (running) {
            displayMenu();

            int choice = readInt("Enter your choice: ");

            try {
                switch (choice) {
                    case 1 -> createTreatmentCourse();
                    case 2 -> allocatePractitioner();
                    case 3 -> addMedicalService();
                    case 4 -> checkAllergy();
                    case 5 -> viewEstimatedCost();
                    case 6 -> approveTreatment();
                    case 7 -> startTreatment();
                    case 8 -> completeTreatment();
                    case 9 -> cancelTreatment();
                    case 10 -> restartTreatment();
                    case 11 -> addPrescription();
                    case 12 -> generateInvoice();
                    case 13 -> viewTreatmentCourses();
                    case 14 -> viewSystemSummary();
                    case 0 -> {
                        running = false;
                        System.out.println("Thank you for using LHM System.");
                    }
                    default -> System.out.println("Invalid menu choice.");
                }
            } catch (IllegalArgumentException |
                     IllegalStateException exception) {

                System.out.println("Operation failed: "
                        + exception.getMessage());
            }

            System.out.println();
        }

        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("\n========== MAIN MENU ==========");
        System.out.println("1. Create treatment course");
        System.out.println("2. Allocate practitioner");
        System.out.println("3. Add medical service");
        System.out.println("4. Check client allergy");
        System.out.println("5. Estimate treatment cost");
        System.out.println("6. Approve treatment estimate");
        System.out.println("7. Start treatment");
        System.out.println("8. Complete treatment");
        System.out.println("9. Cancel treatment");
        System.out.println("10. Restart treatment");
        System.out.println("11. Add prescription");
        System.out.println("12. Generate invoice");
        System.out.println("13. View all treatment courses");
        System.out.println("14. View system summary");
        System.out.println("0. Exit");
        System.out.println("===============================");
    }

    private static void createTreatmentCourse() {

        System.out.print("Enter client ID: ");
        String clientId = scanner.nextLine();

        System.out.print("Enter client full name: ");
        String name = scanner.nextLine();

        System.out.print("Enter client email: ");
        String email = scanner.nextLine();

        MedicalHistory history = new MedicalHistory();

        System.out.print("Enter existing medical condition "
                + "(or press Enter): ");
        String condition = scanner.nextLine();

        if (!condition.isBlank()) {
            history.addCondition(condition);
        }

        System.out.print("Enter allergy (or press Enter): ");
        String allergy = scanner.nextLine();

        if (!allergy.isBlank()) {
            history.addAllergy(allergy);
        }

        Client client = new Client(
                clientId, name, email, history
        );

        System.out.print("Enter treatment course ID: ");
        String courseId = scanner.nextLine();

        TreatmentCourse course =
                system.requestAppointment(courseId, client);

        System.out.println("Treatment course created successfully.");
        System.out.println("Course ID: " + course.getCourseId());
        System.out.println("Status: " + course.getStatus());
    }

    private static void allocatePractitioner() {

        System.out.print("Enter course ID: ");
        String courseId = scanner.nextLine();

        System.out.print("Enter practitioner ID: ");
        String id = scanner.nextLine();

        System.out.print("Enter practitioner name: ");
        String name = scanner.nextLine();

        System.out.print("Enter speciality: ");
        String speciality = scanner.nextLine();

        Practitioner practitioner =
                new Practitioner(id, name, speciality);

        system.allocatePractitioner(courseId, practitioner);

        System.out.println("Practitioner allocated successfully.");
    }

    private static void addMedicalService() {

        System.out.print("Enter course ID: ");
        String courseId = scanner.nextLine();

        System.out.println("1. Consultation");
        System.out.println("2. Surgery");

        int type = readInt("Select service type: ");

        System.out.print("Enter service ID: ");
        String id = scanner.nextLine();

        System.out.print("Enter service name: ");
        String name = scanner.nextLine();

        double fee = readDouble("Enter base fee (AED): ");

        if (type == 1) {
            ConsultationService service =
                    new ConsultationService(id, name, fee);

            system.addService(courseId, service);

        } else if (type == 2) {

            double equipmentFee =
                    readDouble("Enter equipment fee (AED): ");

            SurgeryService service =
                    new SurgeryService(id, name, fee, equipmentFee);

            system.addService(courseId, service);

        } else {
            System.out.println("Invalid service type.");
            return;
        }

        System.out.println("Medical service added successfully.");
    }

    private static void checkAllergy() {

        System.out.print("Enter course ID: ");
        String courseId = scanner.nextLine();

        System.out.print("Enter allergy or substance to check: ");
        String allergy = scanner.nextLine();

        boolean found = system.checkAllergy(courseId, allergy);

        if (found) {
            System.out.println("WARNING: This allergy is recorded "
                    + "in the client's medical history.");
        } else {
            System.out.println("No matching allergy was found "
                    + "in the recorded history.");
        }
    }

    private static void viewEstimatedCost() {

        System.out.print("Enter course ID: ");
        String courseId = scanner.nextLine();

        double cost = system.estimateCost(courseId);

        System.out.printf("Estimated treatment cost: AED %.2f%n", cost);
    }

    private static void approveTreatment() {

        System.out.print("Enter course ID: ");
        String courseId = scanner.nextLine();

        system.approveEstimate(courseId);

        System.out.println("Treatment estimate approved.");
    }

    private static void startTreatment() {

        System.out.print("Enter course ID: ");
        String courseId = scanner.nextLine();

        system.startTreatment(courseId);

        System.out.println("Treatment started successfully.");
    }

    private static void completeTreatment() {

        System.out.print("Enter course ID: ");
        String courseId = scanner.nextLine();

        system.completeCourse(courseId);

        System.out.println("Treatment completed successfully.");
    }

    private static void cancelTreatment() {

        System.out.print("Enter course ID: ");
        String courseId = scanner.nextLine();

        system.cancelCourse(courseId);

        System.out.println("Treatment course cancelled.");
    }

    private static void restartTreatment() {

        System.out.print("Enter course ID: ");
        String courseId = scanner.nextLine();

        double fee = readDouble("Enter restart fee (AED): ");

        system.restartCourse(courseId, fee);

        System.out.println("Treatment course restarted.");
    }

    private static void addPrescription() {

        System.out.print("Enter course ID: ");
        String courseId = scanner.nextLine();

        System.out.print("Enter prescription ID: ");
        String id = scanner.nextLine();

        System.out.print("Enter medication name: ");
        String medication = scanner.nextLine();

        System.out.print("Enter dosage: ");
        String dosage = scanner.nextLine();

        System.out.print("Enter prescribing practitioner: ");
        String practitioner = scanner.nextLine();

        Prescription prescription = new Prescription(
                id, medication, dosage, practitioner
        );

        system.managePrescription(courseId, prescription);

        System.out.println("Prescription added successfully.");
    }

    private static void generateInvoice() {

        System.out.print("Enter course ID: ");
        String courseId = scanner.nextLine();

        System.out.print("Enter invoice ID: ");
        String invoiceId = scanner.nextLine();

        System.out.println("1. Direct client billing");
        System.out.println("2. Insurance billing");

        int type = readInt("Select billing method: ");

        IBillingImplementor billing;
        InsurancePolicy policy = null;

        if (type == 1) {
            billing = new DirectClientBilling();

        } else if (type == 2) {

            System.out.print("Enter insurance policy ID: ");
            String policyId = scanner.nextLine();

            System.out.print("Enter insurance provider: ");
            String provider = scanner.nextLine();

            double coverage =
                    readDouble("Enter coverage percentage: ");

            double surcharge =
                    readDouble("Enter surcharge percentage: ");

            policy = new InsurancePolicy(
                    policyId, provider, coverage, surcharge
            );

            billing = new InsuranceBilling();

        } else {
            System.out.println("Invalid billing method.");
            return;
        }

        Invoice invoice = system.generateInvoice(
                courseId, invoiceId, billing, policy
        );

        System.out.println("\n" + invoice);
    }

    private static void viewTreatmentCourses() {

        if (system.getAllTreatmentCourses().isEmpty()) {
            System.out.println("No treatment courses available.");
            return;
        }

        System.out.println("\n======= TREATMENT COURSES =======");

        for (TreatmentCourse course :
                system.getAllTreatmentCourses()) {

            System.out.println("\nCourse ID: " + course.getCourseId());
            System.out.println("Client: "
                    + course.getClient().getFullName());
            System.out.println("Status: " + course.getStatus());
            System.out.printf("Estimated cost: AED %.2f%n",
                    course.getEstimatedCost());
            System.out.println("Services: "
                    + course.getMedicalServices().size());
        }
    }

    private static void viewSystemSummary() {
        System.out.println("\n" + system.getSystemSummary());
    }

    private static int readInt(String message) {
        while (true) {
            System.out.print(message);

            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static double readDouble(String message) {
        while (true) {
            System.out.print(message);

            try {
                double value =
                        Double.parseDouble(scanner.nextLine().trim());

                if (!Double.isFinite(value) || value < 0) {
                    System.out.println(
                            "Please enter a valid non-negative amount.");
                    continue;
                }

                return value;

            } catch (NumberFormatException exception) {
                System.out.println("Please enter a valid amount.");
            }
        }
    }
}
