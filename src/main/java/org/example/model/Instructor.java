package org.example.model;

public class Instructor extends Person {
    private String course;

    public Instructor(){
        super();
    }

    @Override
    public void mainTask() {
        System.out.println("Main Task: Teach");
    }

    public Instructor(int id, String name, String course){
        super(id, name);
        this.course = course;
    }

    public String getCourse (){
        return course;
    }

    public void setCourse (String course){
        this.course = course;
    }

    @Override
    public String toString() {
        return "Instructor{" +
                "name='" + getName() + '\'' +
                "id='" + getId() + '\'' +
                "course='" + course + '\'' +
                '}';
    }
}
