
package model;

public class InsurancePolicy {

    private final String policyId;
    private String providerName;
    private double coveragePercentage;
    private double surchargePercentage;

    public InsurancePolicy(String policyId, String providerName,
                           double coveragePercentage,
                           double surchargePercentage) {

        if (policyId == null || policyId.isBlank()) {
            throw new IllegalArgumentException("Policy ID is required.");
        }

        if (providerName == null || providerName.isBlank()) {
            throw new IllegalArgumentException(
                    "Insurance provider is required.");
        }

        if (!isValidPercentage(coveragePercentage) ||
                !isValidPercentage(surchargePercentage)) {
            throw new IllegalArgumentException(
                    "Percentages must be between 0 and 100.");
        }

        this.policyId = policyId.trim();
        this.providerName = providerName.trim();
        this.coveragePercentage = coveragePercentage;
        this.surchargePercentage = surchargePercentage;
    }

    private boolean isValidPercentage(double percentage) {
        return Double.isFinite(percentage)
                && percentage >= 0 && percentage <= 100;
    }

    public double calculateCoverage(double treatmentCost) {
        if (!Double.isFinite(treatmentCost) || treatmentCost < 0) {
            throw new IllegalArgumentException(
                    "Treatment cost must be non-negative.");
        }

        return treatmentCost * coveragePercentage / 100;
    }

    public double calculateSurcharge(double treatmentCost) {
        if (!Double.isFinite(treatmentCost) || treatmentCost < 0) {
            throw new IllegalArgumentException(
                    "Treatment cost must be non-negative.");
        }

        return treatmentCost * surchargePercentage / 100;
    }

    public String getPolicyId() {
        return policyId;
    }

    public String getProviderName() {
        return providerName;
    }

    public double getCoveragePercentage() {
        return coveragePercentage;
    }

    public double getSurchargePercentage() {
        return surchargePercentage;
    }
}
