package org.example.model;

public class Course{
    private String courseName;
    private String program;
    private String courseCode;
    private int units;

    public Course (String courseCode, String courseName, String program, int units){
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.program = program;
        this.units = units;
    }

    //   Program
    public String getProgram(){
        return program;
    }

    public void setProgram(String program){
        this.program = program;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public String getCourseName(){
        return courseName;
    }

    public void setCourseName(String courseName){
        this.courseName = courseName;
    }

    public int getUnits() {
        return units;
    }

    public void setUnits(int units) {
        this.units = units;
    }

    @Override
    public String toString() {
        return "Course{" +
                "courseName='" + courseName + '\'' +
                ", program='" + program + '\'' +
                ", id=" + courseCode +
                ", units=" + units +
                '}';
    }
}
