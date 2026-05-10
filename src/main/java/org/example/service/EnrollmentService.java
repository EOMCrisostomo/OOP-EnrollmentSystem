package org.example.service;
import org.example.model.Department;

import java.util.List;

public interface EnrollmentService {
    boolean enrollStudentInSection(int id, int code);
    void viewDepartmentHierarchy();
    void viewSpecificDepartmentHierarchy(String deptID);
    void addDepartment();
    void addSection();

    List<Department> getAllDepartments();
}
