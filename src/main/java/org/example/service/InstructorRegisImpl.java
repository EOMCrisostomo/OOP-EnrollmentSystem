package org.example.service;

import org.example.model.Instructor;
import org.example.model.Section;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class InstructorRegisImpl implements InstructorRegis{
    Scanner scan = new Scanner(System.in);
    private final ArrayList<Instructor> instructors = new ArrayList();
    private final List<Section> allSections;

    public InstructorRegisImpl(List<Section> allSections){
        this.allSections = allSections;
    }

    public void addInstructor (){
        System.out.print("Enter Instructor ID: ");
        int id = scan.nextInt();
        for (Instructor i : instructors){
            if (i.getId() == id){
                System.out.println("Instructor ID [" + id + "] Already Exists!");
                return;
            }
        }
        System.out.print("Enter Instructor Name: ");
        String name = scan.next();
        System.out.print("Enter course taught by Instructor: ");
        String course = scan.next();
        Instructor instructor = new Instructor(id, name, course);
        instructors.add(instructor);
        System.out.println("Instructor Added Successfully! " + instructor);
    }

    @Override
    public boolean assignInstructor(int instructorId, int sectionCode) {
        Instructor instructor = findById(instructorId);
        if (instructor == null){
            System.out.println("Instructor ID [" + instructorId +"] not found!");
            return false;
        }
        for (Section section : allSections) {
            if (section.getSectionCode()==sectionCode){
                section.setInstructor(instructor);
                System.out.println("Successfully Assigned " + instructor + " to Section: " + section);
                return true;
            }
        }
        System.out.println("Section " + sectionCode + " was not found");
        return false;
    }

    public void displayAll(){
        if (instructors.isEmpty()){
            System.out.println("No Registered Instructors");
        }else {
            for (Instructor i : instructors){
                System.out.println(" " + i);
            }
        }
    }
    public void updateInstructor (int id){
        Instructor instructor = findById(id);
        if (instructor == null){
            System.out.println("Instructor ID [" + id + "] not found");
            return;
        }
        try{
            System.out.print("Enter New Name: ");
            String name = scan.next();
            System.out.print("Enter New Course: ");
            String course = scan.next();
            instructor.setName(name);
            instructor.setCourse(course);
            System.out.println("Instructor Updated Successfully " + instructor);
        }catch (Exception e){
            System.out.println("Invalid input!");
        }
    }
    public boolean removeInstructor (int id){
        Instructor instructor = findById(id);
        if (instructor != null){
            instructors.remove(instructor);
            System.out.println("Instructor [" + id + "] Removed Successfully!");
            return true;
        }
        System.out.println("Instructor [" + id + "] not found");
        return false;
    }

    @Override
    public List<Instructor> getAllInstructors() {
        return new ArrayList<>(instructors);
    }

    @Override
    public Instructor findById(int Id) {
        for (Instructor i : instructors){
            if(i.getId() == Id) return i;
        }
        return null;
    }

    @Override
    public void getInstructorDetails(int Id) {
        Instructor instructor = findById(Id);
        if(instructor == null){
            System.out.println("Instructor [" +Id + "] not found");
            return;
        }
        System.out.println("--===Instructor Details===--");
        System.out.println("ID\t : " + instructor.getId());
        System.out.println("Name\t : " + instructor.getName());
        System.out.println("Course\t : " + instructor.getCourse());
        System.out.println("Assigned Sections:");
        boolean found = false;
        for (Section s : allSections){
            if (s.getInstructor() != null && s.getInstructor().getId() == Id){
                System.out.println("\t - " + s.getSectionCode() + " (" + s.getSection() + ")");
                found = true;
            }
        } if (!found) System.out.println("No Sections Assigned");

    }
}
