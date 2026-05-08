package org.example.service;
import org.example.model.Student;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class StudentRegistrationimpl implements StudentRegistration{
    Scanner scan = new Scanner(System.in);
    private final ArrayList<Student> students = new ArrayList();

    public void addStudent (){
        System.out.println("Enter Student ID: ");
        int id = scan.nextInt();
        scan.nextLine();
        for (Student s : students){
            if (s.getId() == id){
                System.out.println("Student ID [" + id + "] Already Exists!");
                return;
            }
        }
        System.out.println("Enter Student Name: ");
        String name = scan.nextLine();
        System.out.println("Enter Student Program: ");
        String program = scan.nextLine();
        Student student = new Student(id, name, program);
        students.add(student);
        System.out.println("Successfully addedd student: " + student);
    }
    public void displayAll(){
        if (students.isEmpty()) {
            System.out.println("No Students Currently Registered");
        } else {
            for (Student s : students) {
                System.out.println(" " + s);
            }
        }
    }


    public void updateStudent (int id){
        Student student = findById(id);
        if (student == null){
            System.out.println("Student with ID " + id + " not found!");
            return;
        }
        try{
            System.out.println("Enter new Name: ");
            String name = scan.nextLine();
            System.out.println("Enter new Program: ");
            String program = scan.nextLine();
            student.setName(name);
            student.setProgram(program);
            System.out.println("Successfully Updated student: " + student);
        } catch (Exception e) {
            System.out.println("Error Invalid Input");
        }
    }
    public Boolean removeStudent (int id){
        Student student = findById(id);
        if (student != null){
            students.remove(student);
            System.out.println("Successfully Removed Student: " + student);
            return true;
        }
        System.out.println("Student with ID: " + id + " Was not found.");
        return false;
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    public Student findById(int id) {
        for (Student s : students){
            if (s.getId()==id) return s;
        }
        return null;
    }
}
