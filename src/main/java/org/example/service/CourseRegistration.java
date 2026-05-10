package org.example.service;

import org.example.model.Course;
import java.util.List;

public interface CourseRegistration {
    void addCourse();
    void displayAll();
    void updateCourse(String courseCode);
    boolean removeCourse(String courseCode);

    List<Course> getAllCourses();

    Course findById(String id);

}
