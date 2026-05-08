package org.example.service;
import org.example.model.Department;
import org.example.model.Section;
import java.util.List;

public interface EnrollmentService {
    boolean enrollStudentinSection(int studentId, String sectionCode);
    void viewDepartmentHierarchy();
    void viewDepartmentHierarchy(String deptID);
    void addDepartment(Department department);
    void addSection(Section section);
    List<Department> getAllDepartments();
}
