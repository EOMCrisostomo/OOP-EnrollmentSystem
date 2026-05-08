package org.example.service;

import org.example.model.Department;
import org.example.model.Section;

import java.util.ArrayList;
import java.util.List;

public class EnrollmentServiceImpl implements EnrollmentService {
    private final List<Department> departments = new ArrayList<>();
    private final List<Section> allSections = new ArrayList<>();

    @Override
    public boolean enrollStudentinSection(int studentId, String sectionCode) {
        return false;
    }

    @Override
    public void viewDepartmentHierarchy() {

    }

    @Override
    public void viewDepartmentHierarchy(String deptID) {

    }

    @Override
    public void addDepartment(Department department) {

    }

    @Override
    public void addSection(Section section) {

    }

    @Override
    public List<Department> getAllDepartments() {
        return List.of();
    }
}
