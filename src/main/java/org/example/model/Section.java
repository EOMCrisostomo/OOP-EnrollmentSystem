package org.example.model;
import java.util.ArrayList;
import java.util.List;

public class Section {
    private String section;
    private String sectionCode;
    private int maxCap;
    private String deptID;
    private Instructor instructor;
    private List<Student> enrolledStudents;

    public Section(){
        this.enrolledStudents = new ArrayList<>();
    }

    public Section(String sectionCode, String section, int maxCap, String deptID){
        this.sectionCode = sectionCode;
        this.section = section;
        this.maxCap = maxCap;
        this.deptID = deptID;
        this.enrolledStudents = new ArrayList<>();
    }

    public String getSection() {
        return section;
    }

    public void setSection(String section) {
        this.section = section;
    }

    public String getSectionCode() {
        return sectionCode;
    }

    public void setSectionCode(String sectionCode) {
        this.sectionCode = sectionCode;
    }

    public int getMaxCap() {
        return maxCap;
    }

    public void setMaxCap(int maxCap) {
        this.maxCap = maxCap;
    }

    public String getDeptID() {
        return deptID;
    }

    public void setDeptID(String deptID) {
        this.deptID = deptID;
    }

    public Instructor getInstructor() {
        return instructor;
    }

    public void setInstructor(Instructor instructor) {
        this.instructor = instructor;
    }

    public List<Student> getEnrolledStudents() {
        return enrolledStudents;
    }

    public void setEnrolledStudents(List<Student> enrolledStudents) {
        this.enrolledStudents = enrolledStudents;
    }

    public int getCurrentEnrollment(){
        return enrolledStudents.size();
    }
    public boolean isFull() {
        return enrolledStudents.size() >= maxCap;
    }
    public void addStudent (Student student){
        enrolledStudents.add(student);
    }

    @Override
    public String toString() {
        return String.format("Section{code='%s', name='%s', capacity=%d/%d, dept='%s'",
                sectionCode, section, enrolledStudents.size(), maxCap, deptID);
    }
}
