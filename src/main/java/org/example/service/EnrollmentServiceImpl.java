package org.example.service;

import org.example.model.Department;
import org.example.model.Section;
import org.example.model.Student;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EnrollmentServiceImpl implements EnrollmentService {
    private final List<Department> departments = new ArrayList<>();
    private final List<Section> allSections = new ArrayList<>();
    Scanner scan = new Scanner(System.in);
    private StudentRegistrationimpl sRegis;
    public EnrollmentServiceImpl(StudentRegistrationimpl sRegis){
        this.sRegis = sRegis;
    }

    public List<Section>getAllSections(){
        return allSections;
    }

    @Override
    public boolean enrollStudentInSection(int id, int code) {
        Student student = sRegis.findById(id);
        if (student == null){
            System.out.println("Student ID [" + id + "] not found");
            return false;
        }
        Section section = findSectionById(code);
        if (section == null){
            System.out.println("Section [" + code + "] not Found");
            return false;
        } if (section.isFull()) {
            System.out.println("Unable to add Student [" + id + "] to Section [" + code + "], Section is full " + section.getCurrentEnrollment() + "/" + section.getMaxCap());
            return false;
        }
        for (Student s: section.getEnrolledStudents()){
            if (s.getId() == id){
                System.out.println("Student [" + id + "] is already enrolled in [" + code + "]");
                return false;
            }
        }
        section.addStudent(student);
        System.out.println("Student [" + id + "] Successfully added to Section [" + code + "]");
        return true;
    }

    @Override
    public void viewDepartmentHierarchy() {
        if(departments.isEmpty()){
            System.out.println("No Departments Registered");
            return;
        }
        System.out.println("===========Departments===========");
        for (Department dept : departments){
            printDepartment(dept);
            System.out.println("=================================");

        }
    }

    @Override
    public void viewSpecificDepartmentHierarchy(String deptID) {
        Department dept = findDepartmentById(deptID);
        if(dept == null){
            System.out.println("No Departments Registered");
            return;
        }
        System.out.println("===========Departments===========");
            printDepartment(dept);
            System.out.println("=================================");
    }

    @Override
    public void addDepartment() {
        System.out.print("Enter Department ID: ");
        String dept = scan.nextLine();
        for (Department d : departments){
            if (d.getDeptID().equalsIgnoreCase(dept)){
                System.out.println("Department ID [" + dept + "] Already Exists");
                return;
            }
        }
        System.out.print("Enter Department Name: ");
        String deptName = scan.nextLine();
        Department department = new Department(deptName, dept);
        departments.add(department);
        System.out.println("Successfully Added new Department |" + department);
    }

    @Override
    public void addSection() {
        System.out.print("Enter Department ID: ");
        String dept = scan.nextLine();
        Department department = findDepartmentById(dept);
        if(department == null){
            System.out.println("Department ID [" + dept + "] Not found");
            return;
        }
        System.out.print("Enter Section Code: ");
        int code = scan.nextInt();
        for (Section s : allSections) {
            if (s.getSectionCode()==code){
                System.out.println("Section code [" + code + "] Already Exists");
                return;
            }
        }
        System.out.print("Enter Section Name: ");
        String secName = scan.nextLine();
        System.out.println("Enter Section Max Capacity: ");
        int cap = scan.nextInt();
        Section section = new Section(code, secName, cap, dept);
        department.addSection(section);
        allSections.add(section);
    }

    @Override
    public List<Department> getAllDepartments() {
        return new ArrayList<>(departments);
    }
    private void printDepartment(Department dept){
        System.out.println("Department: " + dept.getDeptName() + " [" + dept.getDeptID() + "]");
        if (dept.getSections().isEmpty()){
            System.out.println("No Sections Assigned to this department");
        }else {
            for (Section section : dept.getSections()){
                printSection(section);
            }
        }
    }

    private void printSection(Section section) {
        System.out.println("SECTION: " + section.getSectionCode() + " - " + section.getSection() +
                " [" + section.getCurrentEnrollment() + "/" + section.getMaxCap() + " students]");
        if (section.getInstructor() != null) {
            System.out.println("Instructor: " + section.getInstructor().getName() + " (ID: " + section.getInstructor().getId() + ")");
        } else {
            System.out.println("Instructor: Not Assigned");
        }
        if (section.getEnrolledStudents().isEmpty()) {
            System.out.println("No Students Currently Enrolled");
        } else {
            System.out.println("Students: ");
            for (Student s: section.getEnrolledStudents()){
                System.out.println(" [" + s.getId() + "] - " + s.getName() + " | " + s.getProgram());
            }
        }
    }
    private Department findDepartmentById(String deptId){
        for (Department d : departments){
            if(d.getDeptID().equalsIgnoreCase(deptId)) return d;
        }
        return null;
    }
    private Section findSectionById(int code){
        for (Section s : allSections){
            if(s.getSectionCode() == code) return s;
        }
        return null;
    }

    public void addDepartment(Department department) {
        departments.add(department);
    }
    public void addSection(Section section) {
        allSections.add(section);
    }
}
