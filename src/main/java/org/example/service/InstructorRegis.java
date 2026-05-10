package org.example.service;
import org.example.model.Instructor;
import java.util.List;
public interface InstructorRegis {
    void addInstructor();
    void displayAll();
    boolean assignInstructor(int InstructorId, int sectionCode);
    void updateInstructor(int Id);
    boolean removeInstructor(int Id);

    List<Instructor> getAllInstructors();

    Instructor findById(int Id);
    void getInstructorDetails(int Id);
}
