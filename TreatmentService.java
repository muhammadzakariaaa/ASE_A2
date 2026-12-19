
package service;

import model.Client;
import model.TreatmentCourse;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class TreatmentService {

    private final Map<String, TreatmentCourse> treatmentCourses;

    public TreatmentService() {
        treatmentCourses = new LinkedHashMap<>();
    }

    public TreatmentCourse createTreatmentCourse(
            String courseId, Client client) {

        if (treatmentCourses.containsKey(courseId)) {
            throw new IllegalArgumentException(
                    "A treatment course with this ID already exists.");
        }

        TreatmentCourse course = new TreatmentCourse(courseId, client);
        treatmentCourses.put(course.getCourseId(), course);

        return course;
    }

    public TreatmentCourse findTreatmentCourse(String courseId) {
        TreatmentCourse course = treatmentCourses.get(courseId);

        if (course == null) {
            throw new IllegalArgumentException(
                    "Treatment course not found: " + courseId);
        }

        return course;
    }

    public List<TreatmentCourse> getAllTreatmentCourses() {
        return Collections.unmodifiableList(
                new ArrayList<>(treatmentCourses.values()));
    }

    public boolean removeTreatmentCourse(String courseId) {
        return treatmentCourses.remove(courseId) != null;
    }

    public int getTotalTreatmentCourses() {
        return treatmentCourses.size();
    }
}
