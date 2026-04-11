package org.example.service;

import org.example.model.Department;

import java.util.List;

public interface DepartmentReg {
    void saveDepartment();
    List<Department> displayDepartment();
    void updateDepartment(String id);
    String removeDepartment(String id);
}
