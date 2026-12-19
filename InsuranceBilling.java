
package billing;

import model.Invoice;
import model.InsurancePolicy;

public class InsuranceBilling implements IBillingImplementor {

    @Override
    public Invoice generateInvoice(
            String invoiceId,
            double treatmentCost,
            InsurancePolicy insurancePolicy) {

        if (insurancePolicy == null) {
            throw new IllegalArgumentException(
                    "Insurance policy is required.");
        }

        double coverage =
                insurancePolicy.calculateCoverage(treatmentCost);

        double surcharge =
                insurancePolicy.calculateSurcharge(treatmentCost);

        return new Invoice(
                invoiceId,
                treatmentCost,
                coverage,
                surcharge
        );
    }

    @Override
    public String getBillingMethod() {
        return "Insurance Billing";
    }
}
