
package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TreatmentCourse {

    public enum Status {
        PLANNED,
        APPROVED,
        IN_PROGRESS,
        COMPLETED,
        CANCELLED
    }

    private final String courseId;
    private final Client client;
    private Practitioner contactPractitioner;
    private final List<Practitioner> practitioners;
    private final List<MedicalService> medicalServices;

    private Status status;
    private double estimatedCost;
    private double finalCost;
    private boolean clientApproved;
    private LocalDate startDate;
    private LocalDate completionDate;

    public TreatmentCourse(String courseId, Client client) {

        if (courseId == null || courseId.isBlank()) {
            throw new IllegalArgumentException("Course ID is required.");
        }

        if (client == null) {
            throw new IllegalArgumentException("A valid client is required.");
        }

        this.courseId = courseId.trim();
        this.client = client;
        this.practitioners = new ArrayList<>();
        this.medicalServices = new ArrayList<>();
        this.status = Status.PLANNED;
        this.estimatedCost = 0.0;
        this.finalCost = 0.0;
        this.clientApproved = false;
    }

    public void allocateContactPractitioner(Practitioner practitioner) {
        if (practitioner == null) {
            throw new IllegalArgumentException(
                    "Contact practitioner is required.");
        }
        this.contactPractitioner = practitioner;
    }

    public void addPractitioner(Practitioner practitioner) {
        if (practitioner == null) {
            throw new IllegalArgumentException(
                    "Practitioner cannot be null.");
        }

        if (!practitioners.contains(practitioner)) {
            practitioners.add(practitioner);
        }
    }

    public void addService(MedicalService service) {
        if (service == null) {
            throw new IllegalArgumentException(
                    "Medical service cannot be null.");
        }

        if (status == Status.COMPLETED ||
                status == Status.CANCELLED) {
            throw new IllegalStateException(
                    "Cannot modify a completed or cancelled course.");
        }

        medicalServices.add(service);
        estimatedCost = calculateEstimatedCost();
    }

    public double calculateEstimatedCost() {
        double total = 0.0;

        for (MedicalService service : medicalServices) {
            total += service.calculateFee();
        }

        return total;
    }

    public void approveEstimate() {
        if (status != Status.PLANNED) {
            throw new IllegalStateException(
                    "Only a planned course can be approved.");
        }

        if (medicalServices.isEmpty()) {
            throw new IllegalStateException(
                    "At least one medical service is required.");
        }

        if (calculateEstimatedCost() < 0) {
            throw new IllegalStateException(
                    "Estimated cost cannot be negative.");
        }

        estimatedCost = calculateEstimatedCost();
        clientApproved = true;
        status = Status.APPROVED;
    }

    public void startTreatment() {
        if (!clientApproved || status != Status.APPROVED) {
            throw new IllegalStateException(
                    "Treatment requires client approval.");
        }

        startDate = LocalDate.now();
        status = Status.IN_PROGRESS;
    }

    public void completeCourse() {
        if (status != Status.IN_PROGRESS) {
            throw new IllegalStateException(
                    "Only an in-progress course can be completed.");
        }

        completionDate = LocalDate.now();
        finalCost = calculateEstimatedCost();
        status = Status.COMPLETED;
    }

    public void cancelCourse() {
        if (status == Status.COMPLETED ||
                status == Status.CANCELLED) {
            throw new IllegalStateException(
                    "This course cannot be cancelled.");
        }

        status = Status.CANCELLED;
        clientApproved = false;
    }

    public void restartCourse() {
        if (status != Status.CANCELLED) {
            throw new IllegalStateException(
                    "Only a cancelled course can be restarted.");
        }

        status = Status.PLANNED;
        clientApproved = false;
        estimatedCost = calculateEstimatedCost();
        finalCost = 0.0;
        startDate = null;
        completionDate = null;
    }

    public String getCourseId() {
        return courseId;
    }

    public Client getClient() {
        return client;
    }

    public Practitioner getContactPractitioner() {
        return contactPractitioner;
    }

    public List<Practitioner> getPractitioners() {
        return Collections.unmodifiableList(practitioners);
    }

    public List<MedicalService> getMedicalServices() {
        return Collections.unmodifiableList(medicalServices);
    }

    public Status getStatus() {
        return status;
    }

    public double getEstimatedCost() {
        return estimatedCost;
    }

    public double getFinalCost() {
        return finalCost;
    }

    public boolean isClientApproved() {
        return clientApproved;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getCompletionDate() {
        return completionDate;
    }
}
