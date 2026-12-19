
package service;

import billing.IBillingImplementor;
import model.Client;
import model.InsurancePolicy;
import model.Invoice;
import model.MedicalService;
import model.Prescription;
import model.Practitioner;
import model.TreatmentCourse;
import model.ConsultationService;
import validation.TreatmentRules;

import java.util.LinkedHashMap;
import java.util.Map;

public class LHMSystem {

    private final TreatmentService treatmentService;
    private final Map<String, Prescription> prescriptions;
    private final Map<String, Invoice> invoices;
    private int restartCounter;

    public LHMSystem() {
        treatmentService = new TreatmentService();
        prescriptions = new LinkedHashMap<>();
        invoices = new LinkedHashMap<>();
        restartCounter = 0;
    }

    // Create a treatment course following an appointment request.
    public TreatmentCourse requestAppointment(
            String courseId, Client client) {

        return treatmentService.createTreatmentCourse(courseId, client);
    }

    // Allocate the main contact practitioner.
    public void allocatePractitioner(
            String courseId, Practitioner practitioner) {

        TreatmentCourse course =
                treatmentService.findTreatmentCourse(courseId);

        course.allocateContactPractitioner(practitioner);
        course.addPractitioner(practitioner);
    }

    // Add an additional practitioner to a treatment course.
    public void addPractitioner(
            String courseId, Practitioner practitioner) {

        TreatmentCourse course =
                treatmentService.findTreatmentCourse(courseId);

        course.addPractitioner(practitioner);
    }

    // Add a medical service to the treatment course.
    public void addService(
            String courseId, MedicalService service) {

        TreatmentCourse course =
                treatmentService.findTreatmentCourse(courseId);

        course.addService(service);
    }

    // Check whether a proposed medication conflicts with a recorded allergy.
    public boolean checkAllergy(
            String courseId, String medicationAllergy) {

        TreatmentCourse course =
                treatmentService.findTreatmentCourse(courseId);

        return course.getClient().getMedicalHistory()
                .hasAllergy(medicationAllergy);
    }

    // Calculate the treatment estimate.
    public double estimateCost(String courseId) {
        TreatmentCourse course =
                treatmentService.findTreatmentCourse(courseId);

        return course.calculateEstimatedCost();
    }

    // Record the client's approval.
    public void approveEstimate(String courseId) {
        TreatmentCourse course =
                treatmentService.findTreatmentCourse(courseId);

        course.approveEstimate();
    }

    // Begin the approved treatment.
    public void startTreatment(String courseId) {
        TreatmentCourse course =
                treatmentService.findTreatmentCourse(courseId);

        course.startTreatment();
    }

    // Complete treatment.
    public void completeCourse(String courseId) {
        TreatmentCourse course =
                treatmentService.findTreatmentCourse(courseId);

        course.completeCourse();
    }

    // Cancel a treatment course.
    public void cancelCourse(String courseId) {
        TreatmentCourse course =
                treatmentService.findTreatmentCourse(courseId);

        course.cancelCourse();
    }

    // Restart a cancelled course and apply the restart fee.
    public void restartCourse(String courseId, double restartFee) {

        if (!Double.isFinite(restartFee) || restartFee < 0) {
            throw new IllegalArgumentException(
                    "Restart fee must be non-negative.");
        }

        TreatmentCourse course =
                treatmentService.findTreatmentCourse(courseId);

        course.restartCourse();

        if (restartFee > 0) {
            restartCounter++;

            MedicalService fee = new ConsultationService(
                    courseId + "-RESTART-" + restartCounter,
                    "Treatment Course Restart Fee",
                    restartFee
            );

            course.addService(fee);
        }
    }

    // Add a prescription to an existing treatment course.
    public void managePrescription(
            String courseId, Prescription prescription) {

        TreatmentCourse course =
                treatmentService.findTreatmentCourse(courseId);

        if (!TreatmentRules.canAddPrescription(course, prescription)) {
            throw new IllegalStateException(
                    "Prescription cannot be added to this course.");
        }

        if (prescriptions.containsKey(prescription.getPrescriptionId())) {
            throw new IllegalArgumentException(
                    "Prescription ID already exists.");
        }

        prescriptions.put(prescription.getPrescriptionId(), prescription);
    }

    // Generate an invoice using the selected Bridge billing implementation.
    public Invoice generateInvoice(
            String courseId,
            String invoiceId,
            IBillingImplementor billingMethod,
            InsurancePolicy insurancePolicy) {

        TreatmentCourse course =
                treatmentService.findTreatmentCourse(courseId);

        if (course.getStatus() != TreatmentCourse.Status.COMPLETED) {
            throw new IllegalStateException(
                    "An invoice can only be generated after completion.");
        }

        if (billingMethod == null) {
            throw new IllegalArgumentException(
                    "A billing method is required.");
        }

        if (invoices.containsKey(invoiceId)) {
            throw new IllegalArgumentException(
                    "Invoice ID already exists.");
        }

        Invoice invoice = billingMethod.generateInvoice(
                invoiceId,
                course.getFinalCost(),
                insurancePolicy
        );

        invoices.put(invoiceId, invoice);
        return invoice;
    }

    public TreatmentCourse findTreatmentCourse(String courseId) {
        return treatmentService.findTreatmentCourse(courseId);
    }

    public Invoice findInvoice(String invoiceId) {
        Invoice invoice = invoices.get(invoiceId);

        if (invoice == null) {
            throw new IllegalArgumentException(
                    "Invoice not found: " + invoiceId);
        }

        return invoice;
    }

    public Prescription findPrescription(String prescriptionId) {
        Prescription prescription = prescriptions.get(prescriptionId);

        if (prescription == null) {
            throw new IllegalArgumentException(
                    "Prescription not found: " + prescriptionId);
        }

        return prescription;
    }

    public java.util.List<TreatmentCourse> getAllTreatmentCourses() {
        return treatmentService.getAllTreatmentCourses();
    }

    public String getSystemSummary() {
        return "LHM Treatment Management System"
                + "\nTotal treatment courses: "
                + treatmentService.getTotalTreatmentCourses()
                + "\nTotal prescriptions: " + prescriptions.size()
                + "\nTotal invoices: " + invoices.size();
    }
}
