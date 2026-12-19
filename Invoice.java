
package model;

import java.time.LocalDate;

public class Invoice {

    private final String invoiceId;
    private final double treatmentCost;
    private final double insuranceCoverage;
    private final double surcharge;
    private final double totalAmount;
    private final LocalDate invoiceDate;

    public Invoice(String invoiceId, double treatmentCost,
                   double insuranceCoverage, double surcharge) {

        if (invoiceId == null || invoiceId.isBlank()) {
            throw new IllegalArgumentException("Invoice ID is required.");
        }

        if (!Double.isFinite(treatmentCost) || treatmentCost < 0
                || !Double.isFinite(insuranceCoverage)
                || insuranceCoverage < 0
                || !Double.isFinite(surcharge) || surcharge < 0
                || insuranceCoverage > treatmentCost) {
            throw new IllegalArgumentException(
                    "Invalid invoice amounts.");
        }

        this.invoiceId = invoiceId.trim();
        this.treatmentCost = treatmentCost;
        this.insuranceCoverage = insuranceCoverage;
        this.surcharge = surcharge;
        this.totalAmount = treatmentCost - insuranceCoverage + surcharge;
        this.invoiceDate = LocalDate.now();
    }

    public String getInvoiceId() {
        return invoiceId;
    }

    public double getTreatmentCost() {
        return treatmentCost;
    }

    public double getInsuranceCoverage() {
        return insuranceCoverage;
    }

    public double getSurcharge() {
        return surcharge;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public LocalDate getInvoiceDate() {
        return invoiceDate;
    }

    @Override
    public String toString() {
        return "INVOICE: " + invoiceId
                + "\nDate: " + invoiceDate
                + "\nTreatment cost: AED " + treatmentCost
                + "\nInsurance coverage: AED " + insuranceCoverage
                + "\nSurcharge: AED " + surcharge
                + "\nTotal payable: AED " + totalAmount;
    }
}
