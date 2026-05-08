package org.example.service;
import org.example.model.Student;
import java.util.List;
public interface StudentRegistration {
    void addStudent();
    void displayAll();
    void updateStudent(int id);
    Boolean removeStudent(int id);
    List<Student> getAllStudents();
    Student findById(int id);

}