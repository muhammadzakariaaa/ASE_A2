
package billing;

import model.Invoice;
import model.InsurancePolicy;

public interface IBillingImplementor {

    Invoice generateInvoice(
            String invoiceId,
            double treatmentCost,
            InsurancePolicy insurancePolicy
    );

    String getBillingMethod();
}
