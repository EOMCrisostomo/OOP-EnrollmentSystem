package org.example.service;
import org.example.model.Department;
import org.example.model.Section;
import java.util.List;

public interface EnrollmentService {
    boolean enrollStudentinSection();
    void viewDepartmentHierarchy();
    void viewSpecificDepartmentHierarchy(String deptID);
    void addDepartment();
    void addSection();
    List<Department> getAllDepartments();
}
