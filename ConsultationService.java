
package model;

public class ConsultationService extends MedicalService {

    public ConsultationService(String serviceId, String serviceName,
                               double baseFee) {
        super(serviceId, serviceName, baseFee);
    }

    @Override
    public double calculateFee() {
        return getBaseFee();
    }
}
