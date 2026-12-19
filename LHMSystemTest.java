
package tests;

import service.LHMSystem;
import model.Client;
import model.MedicalHistory;
import model.TreatmentCourse;
import model.ConsultationService;
import model.Prescription;
import model.Invoice;
import billing.DirectClientBilling;
import org.junit.jupiter.api.Test;



import static org.junit.jupiter.api.Assertions.*;

class LHMSystemTest {

    private Client createClient() {
        MedicalHistory history = new MedicalHistory();
        history.addAllergy("Penicillin");

        return new Client(
                "CL100",
                "Ahmed Ali",
                "ahmed@example.com",
                history
        );
    }

    @Test
    void systemShouldCreateTreatmentCourse() {
        LHMSystem system = new LHMSystem();

        TreatmentCourse course =
                system.requestAppointment("TC100", createClient());

        assertNotNull(course);
        assertEquals("TC100", course.getCourseId());
    }

    @Test
    void systemShouldDetectRecordedAllergy() {
        LHMSystem system = new LHMSystem();

        system.requestAppointment("TC101", createClient());

        assertTrue(system.checkAllergy("TC101", "Penicillin"));
        assertFalse(system.checkAllergy("TC101", "Aspirin"));
    }

    @Test
    void systemShouldEstimateTreatmentCost() {
        LHMSystem system = new LHMSystem();

        system.requestAppointment("TC102", createClient());

        system.addService(
                "TC102",
                new ConsultationService("S100", "Consultation", 250)
        );

        assertEquals(250.0, system.estimateCost("TC102"), 0.01);
    }

    @Test
    void systemShouldRejectInvoiceBeforeCourseCompletion() {
        LHMSystem system = new LHMSystem();

        system.requestAppointment("TC103", createClient());

        assertThrows(IllegalStateException.class, () ->
                system.generateInvoice(
                        "TC103",
                        "INV100",
                        new DirectClientBilling(),
                        null
                )
        );
    }

    @Test
    void systemShouldGenerateInvoiceAfterCompletion() {
        LHMSystem system = new LHMSystem();

        system.requestAppointment("TC104", createClient());

        system.addService(
                "TC104",
                new ConsultationService("S101", "Consultation", 500)
        );

        system.estimateCost("TC104");
        system.approveEstimate("TC104");
        system.startTreatment("TC104");
        system.completeCourse("TC104");

        Invoice invoice = system.generateInvoice(
                "TC104",
                "INV101",
                new DirectClientBilling(),
                null
        );

        assertNotNull(invoice);
        assertEquals(500.0, invoice.getTotalAmount(), 0.01);
    }

    @Test
    void systemShouldStorePrescription() {
        LHMSystem system = new LHMSystem();

        system.requestAppointment("TC105", createClient());

    Prescription prescription = new Prescription(
        "RX100",
        "Paracetamol",
        "500mg",
        "Dr Ahmed"
);

        system.managePrescription("TC105", prescription);

        assertEquals(
                "RX100",
                system.findPrescription("RX100").getPrescriptionId()
        );
    }

    @Test
    void systemSummaryShouldShowCourseCount() {
        LHMSystem system = new LHMSystem();

        system.requestAppointment("TC106", createClient());

        assertTrue(system.getSystemSummary()
                .contains("Total treatment courses: 1"));
    }
}
