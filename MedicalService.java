
package model;

public abstract class MedicalService {

    private final String serviceId;
    private String serviceName;
    private double baseFee;

    public MedicalService(String serviceId, String serviceName,
                          double baseFee) {

        if (serviceId == null || serviceId.isBlank()) {
            throw new IllegalArgumentException("Service ID is required.");
        }

        if (serviceName == null || serviceName.isBlank()) {
            throw new IllegalArgumentException(
                    "Service name is required.");
        }

        if (!Double.isFinite(baseFee) || baseFee < 0) {
            throw new IllegalArgumentException(
                    "Base fee must be a valid non-negative amount.");
        }

        this.serviceId = serviceId.trim();
        this.serviceName = serviceName.trim();
        this.baseFee = baseFee;
    }

    public String getServiceId() {
        return serviceId;
    }

    public String getServiceName() {
        return serviceName;
    }

    public double getBaseFee() {
        return baseFee;
    }

    public void setServiceName(String serviceName) {
        if (serviceName == null || serviceName.isBlank()) {
            throw new IllegalArgumentException(
                    "Service name is required.");
        }
        this.serviceName = serviceName.trim();
    }

    public void setBaseFee(double baseFee) {
        if (!Double.isFinite(baseFee) || baseFee < 0) {
            throw new IllegalArgumentException(
                    "Base fee must be a valid non-negative amount.");
        }
        this.baseFee = baseFee;
    }

    public abstract double calculateFee();

    @Override
    public String toString() {
        return serviceName + " - AED " + calculateFee();
    }
}
