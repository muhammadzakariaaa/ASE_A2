
package model;

public class Practitioner {

    private final String practitionerId;
    private String fullName;
    private String speciality;

    public Practitioner(String practitionerId, String fullName,
                        String speciality) {

        if (practitionerId == null || practitionerId.isBlank()) {
            throw new IllegalArgumentException(
                    "Practitioner ID is required.");
        }

        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException(
                    "Practitioner name is required.");
        }

        this.practitionerId = practitionerId.trim();
        this.fullName = fullName.trim();
        this.speciality = speciality == null ? "" : speciality.trim();
    }

    public String getPractitionerId() {
        return practitionerId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getSpeciality() {
        return speciality;
    }

    public void setFullName(String fullName) {
        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException(
                    "Practitioner name is required.");
        }
        this.fullName = fullName.trim();
    }

    public void setSpeciality(String speciality) {
        this.speciality = speciality == null ? "" : speciality.trim();
    }

    @Override
    public String toString() {
        return practitionerId + " - " + fullName
                + " (" + speciality + ")";
    }
}
