
package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MedicalHistory {

    private final List<String> conditions;
    private final List<String> allergies;
    private String notes;

    public MedicalHistory() {
        this.conditions = new ArrayList<>();
        this.allergies = new ArrayList<>();
        this.notes = "";
    }

    public void addCondition(String condition) {
        if (condition == null || condition.isBlank()) {
            throw new IllegalArgumentException("Condition cannot be empty.");
        }
        conditions.add(condition.trim());
    }

    public void addAllergy(String allergy) {
        if (allergy == null || allergy.isBlank()) {
            throw new IllegalArgumentException("Allergy cannot be empty.");
        }
        allergies.add(allergy.trim());
    }

    public boolean hasAllergy(String allergy) {
        if (allergy == null || allergy.isBlank()) {
            return false;
        }

        return allergies.stream()
                .anyMatch(existing ->
                        existing.equalsIgnoreCase(allergy.trim()));
    }

    public List<String> getConditions() {
        return Collections.unmodifiableList(conditions);
    }

    public List<String> getAllergies() {
        return Collections.unmodifiableList(allergies);
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes == null ? "" : notes.trim();
    }
}
