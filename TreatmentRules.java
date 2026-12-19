
package validation;

import model.TreatmentCourse;
import model.Prescription;

public class TreatmentRules {

    private TreatmentRules() {
        // Utility class: prevent object creation.
    }

    // OCL-01: A treatment course must have a valid client.
    public static boolean hasValidClient(TreatmentCourse course) {
        return course != null && course.getClient() != null;
    }

    // OCL-02: Estimated cost must be non-negative.
    public static boolean hasValidEstimatedCost(TreatmentCourse course) {
        return course != null
                && Double.isFinite(course.getEstimatedCost())
                && course.getEstimatedCost() >= 0;
    }

    // OCL-03: Treatment cannot start without client approval.
    public static boolean canStartTreatment(TreatmentCourse course) {
        return course != null
                && course.isClientApproved()
                && course.getStatus() == TreatmentCourse.Status.APPROVED;
    }

    // OCL-04: A completed course must have a completion date.
    public static boolean hasCompletionDate(TreatmentCourse course) {
        return course != null
                && (course.getStatus() != TreatmentCourse.Status.COMPLETED
                || course.getCompletionDate() != null);
    }

    // OCL-05: At least one medical service is required for approval.
    public static boolean hasMedicalServices(TreatmentCourse course) {
        return course != null
                && !course.getMedicalServices().isEmpty();
    }

    // OCL-06: Only a cancelled course can be restarted.
    public static boolean canRestartCourse(TreatmentCourse course) {
        return course != null
                && course.getStatus() == TreatmentCourse.Status.CANCELLED;
    }

    // OCL-07: A prescription must be associated with an existing course.
    public static boolean canAddPrescription(
            TreatmentCourse course, Prescription prescription) {

        return course != null
                && prescription != null
                && course.getStatus() != TreatmentCourse.Status.CANCELLED;
    }

    // Additional rule: A completed course cannot be modified.
    public static boolean canModifyCourse(TreatmentCourse course) {
        return course != null
                && course.getStatus() != TreatmentCourse.Status.COMPLETED
                && course.getStatus() != TreatmentCourse.Status.CANCELLED;
    }
}
