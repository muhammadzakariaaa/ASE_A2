
package billing;

import model.Invoice;
import model.InsurancePolicy;

public class DirectClientBilling implements IBillingImplementor {

    @Override
    public Invoice generateInvoice(
            String invoiceId,
            double treatmentCost,
            InsurancePolicy insurancePolicy) {

        return new Invoice(
                invoiceId,
                treatmentCost,
                0.0,
                0.0
        );
    }

    @Override
    public String getBillingMethod() {
        return "Direct Client Billing";
    }
}
