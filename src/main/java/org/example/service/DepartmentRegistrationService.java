package org.example.service;


import org.example.model.Department;
import org.example.model.Instructor;
import org.example.model.Student;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DepartmentRegistrationService implements DepartmentReg{
    List<Department> departments;
    List<Instructor> instructorArrayList;
    Scanner scan = new Scanner(System.in);

    public DepartmentRegistrationService(){
        this.departments = new ArrayList<>();
        this.instructorArrayList = new ArrayList<>();
    }

    public void saveDepartment (){
        System.out.print("Enter Deparment Name: ");
        String deptName = scan.next();
        System.out.print("Enter Department ID: ");
        String deptID = scan.next();
        departments.add(new Department(deptName, deptID));
    }
    public List<Department> displayDepartment(){
        return departments.stream().toList();
    }

    public void updateDepartment (String id){
        for (int i = 0; i < departments.size(); i++){
            if(departments.get(i).getDeptID() == (id)){
                System.out.print("Enter Department Name: ");
                String deptName = scan.next();
                departments.set(i, new Department(id, deptName));
                break;
            }
        }
    }
    public String removeDepartment (String id){
        for (int i = 0; i < departments.size(); i++){
            if(departments.get(i).getDeptID() == (id)){
                departments.remove(i);
                return "Successfully Deleted";
            }
        }
        return "Error";
    }
}
