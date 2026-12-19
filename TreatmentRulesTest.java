
package tests;

import model.Client;
import model.MedicalHistory;
import model.TreatmentCourse;
import validation.TreatmentRules;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TreatmentRulesTest {

    private Client createClient() {
        MedicalHistory history = new MedicalHistory();
        history.addAllergy("Penicillin");

        return new Client(
                "CL002",
                "Ahmed Ali",
                "ahmed@example.com",
                history
        );
    }

    @Test
    void validClientShouldPassValidation() {
        TreatmentCourse course =
                new TreatmentCourse("TC010", createClient());

        assertTrue(TreatmentRules.hasValidClient(course));
    }

    @Test
    void nullCourseShouldFailClientValidation() {
        assertFalse(TreatmentRules.hasValidClient(null));
    }

    @Test
    void cancelledCourseShouldBeAllowedToRestart() {
        TreatmentCourse course =
                new TreatmentCourse("TC011", createClient());

        course.cancelCourse();

        assertTrue(TreatmentRules.canRestartCourse(course));
    }

    @Test
    void plannedCourseShouldNotBeAllowedToRestart() {
        TreatmentCourse course =
                new TreatmentCourse("TC012", createClient());

        assertFalse(TreatmentRules.canRestartCourse(course));
    }

    @Test
    void courseShouldNotStartBeforeApproval() {
        TreatmentCourse course =
                new TreatmentCourse("TC013", createClient());

        assertFalse(TreatmentRules.canStartTreatment(course));
    }

    @Test
    void nullCourseShouldNotBeModified() {
        assertFalse(TreatmentRules.canModifyCourse(null));
    }
}
