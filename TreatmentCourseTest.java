
package tests;

import model.Client;
import model.MedicalHistory;
import model.TreatmentCourse;
import model.ConsultationService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TreatmentCourseTest {

    private Client createClient() {
        MedicalHistory history = new MedicalHistory();
        history.addAllergy("Penicillin");

        return new Client(
                "CL001",
                "Ahmed Ali",
                "ahmed@example.com",
                history
        );
    }

    @Test
    void courseShouldBeCreatedWithPlannedStatus() {
        TreatmentCourse course =
                new TreatmentCourse("TC001", createClient());

        assertEquals(TreatmentCourse.Status.PLANNED,
                course.getStatus());
    }

    @Test
    void courseShouldCalculateServiceCost() {
        TreatmentCourse course =
                new TreatmentCourse("TC002", createClient());

        ConsultationService service =
                new ConsultationService("S001", "Consultation", 200);

        course.addService(service);

        assertEquals(200.0, course.calculateEstimatedCost(), 0.01);
    }

    @Test
    void courseShouldNotBeApprovedWithoutServices() {
        TreatmentCourse course =
                new TreatmentCourse("TC003", createClient());

        assertThrows(IllegalStateException.class,
                course::approveEstimate);
    }

    @Test
    void courseShouldBeCancelledSuccessfully() {
        TreatmentCourse course =
                new TreatmentCourse("TC004", createClient());

        course.cancelCourse();

        assertEquals(TreatmentCourse.Status.CANCELLED,
                course.getStatus());
    }

    @Test
    void completedCourseShouldNotBeCancelled() {
        TreatmentCourse course =
                new TreatmentCourse("TC005", createClient());

        course.addService(
                new ConsultationService("S002", "Consultation", 200)
        );

        course.calculateEstimatedCost();
        course.approveEstimate();
        course.startTreatment();
        course.completeCourse();

        assertThrows(IllegalStateException.class,
                course::cancelCourse);
    }
}
