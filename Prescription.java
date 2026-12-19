
package model;

import java.time.LocalDate;

public class Prescription {

    private final String prescriptionId;
    private final String medicationName;
    private final String dosage;
    private final LocalDate issueDate;
    private final String prescribedBy;

    public Prescription(String prescriptionId, String medicationName,
                        String dosage, String prescribedBy) {

        if (prescriptionId == null || prescriptionId.isBlank()
                || medicationName == null || medicationName.isBlank()
                || dosage == null || dosage.isBlank()
                || prescribedBy == null || prescribedBy.isBlank()) {
            throw new IllegalArgumentException(
                    "All prescription fields are required.");
        }

        this.prescriptionId = prescriptionId.trim();
        this.medicationName = medicationName.trim();
        this.dosage = dosage.trim();
        this.prescribedBy = prescribedBy.trim();
        this.issueDate = LocalDate.now();
    }

    public String getPrescriptionId() {
        return prescriptionId;
    }

    public String getMedicationName() {
        return medicationName;
    }

    public String getDosage() {
        return dosage;
    }

    public String getPrescribedBy() {
        return prescribedBy;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    @Override
    public String toString() {
        return "Prescription ID: " + prescriptionId
                + "\nMedication: " + medicationName
                + "\nDosage: " + dosage
                + "\nPrescribed by: " + prescribedBy
                + "\nIssue date: " + issueDate;
    }
}
