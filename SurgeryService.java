
package model;

public class SurgeryService extends MedicalService {

    private final double equipmentFee;

    public SurgeryService(String serviceId, String serviceName,
                          double baseFee, double equipmentFee) {
        super(serviceId, serviceName, baseFee);

        if (!Double.isFinite(equipmentFee) || equipmentFee < 0) {
            throw new IllegalArgumentException(
                    "Equipment fee must be non-negative.");
        }

        this.equipmentFee = equipmentFee;
    }

    @Override
    public double calculateFee() {
        return getBaseFee() + equipmentFee;
    }

    public double getEquipmentFee() {
        return equipmentFee;
    }
}
