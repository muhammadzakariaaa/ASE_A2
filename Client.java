
package model;

public class Client {

    private final String clientId;
    private String fullName;
    private String email;
    private MedicalHistory medicalHistory;

    public Client(String clientId, String fullName, String email,
                  MedicalHistory medicalHistory) {

        if (clientId == null || clientId.isBlank()) {
            throw new IllegalArgumentException("Client ID is required.");
        }

        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException("Client name is required.");
        }

        if (medicalHistory == null) {
            throw new IllegalArgumentException(
                    "Medical history is required.");
        }

        this.clientId = clientId.trim();
        this.fullName = fullName.trim();
        this.email = email == null ? "" : email.trim();
        this.medicalHistory = medicalHistory;
    }

    public String getClientId() {
        return clientId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException("Client name is required.");
        }
        this.fullName = fullName.trim();
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email == null ? "" : email.trim();
    }

    public MedicalHistory getMedicalHistory() {
        return medicalHistory;
    }

    public void setMedicalHistory(MedicalHistory medicalHistory) {
        if (medicalHistory == null) {
            throw new IllegalArgumentException(
                    "Medical history is required.");
        }
        this.medicalHistory = medicalHistory;
    }

    @Override
    public String toString() {
        return "Client ID: " + clientId
                + "\nName: " + fullName
                + "\nEmail: " + email;
    }
}
