package org.example.model;

public class Course{
    private String courseName;
    private String program;
    private int id;

    public Course (int id, String courseName, String program){
        this.id = id;
        this.courseName = courseName;
        this.program = program;
    }

    //   Program
    public String getProgram(){
        return program;
    }

    public void setProgram(String program){
        this.program = program;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCourseName(){
        return courseName;
    }

    public void setCourseName(){
        this.courseName = courseName;
    }


    public String toString() {
        return "Course{" +
                "courseID=" + getId() +
                ", courseName='" + getCourseName() + '\'' +
                ", program='" + getProgram() + '\'' +
                '}';
    }
}
