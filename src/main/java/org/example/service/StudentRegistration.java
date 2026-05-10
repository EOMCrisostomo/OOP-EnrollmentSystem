package org.example.service;
import org.example.model.Student;
import java.util.List;
public interface StudentRegistration {
    void addStudent(int id, String name, String program);
    void displayAll();
    void updateStudent(int id);
    Boolean removeStudent(int id);
    Student findById(int id);

}