
package tests;

import billing.DirectClientBilling;
import billing.InsuranceBilling;
import billing.IBillingImplementor;
import model.InsurancePolicy;
import model.Invoice;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BillingTest {

    @Test
    void directClientBillingShouldChargeFullAmount() {

        IBillingImplementor billing = new DirectClientBilling();

        Invoice invoice = billing.generateInvoice(
                "INV001",
                1000.0,
                null
        );

        assertEquals(1000.0, invoice.getTotalAmount(), 0.01);
    }

    @Test
    void insuranceBillingShouldApplyCoverageAndSurcharge() {

        InsurancePolicy policy = new InsurancePolicy(
                "POL001",
                "Test Insurance",
                80.0,
                10.0
        );

        IBillingImplementor billing = new InsuranceBilling();

        Invoice invoice = billing.generateInvoice(
                "INV002",
                1000.0,
                policy
        );

        assertEquals(800.0, invoice.getInsuranceCoverage(), 0.01);
        assertEquals(100.0, invoice.getSurcharge(), 0.01);
        assertEquals(300.0, invoice.getTotalAmount(), 0.01);
    }

    @Test
    void billingMethodsShouldBeDifferent() {

        IBillingImplementor directBilling =
                new DirectClientBilling();

        IBillingImplementor insuranceBilling =
                new InsuranceBilling();

        assertNotEquals(
                directBilling.getBillingMethod(),
                insuranceBilling.getBillingMethod()
        );
    }
}
