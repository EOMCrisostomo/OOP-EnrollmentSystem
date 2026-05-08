package org.example.service;
import org.example.model.Course;
import java.util.ArrayList;
import java.util.Scanner;

public class CourseRegistrationImpl implements CourseRegistration{
    Scanner scan = new Scanner(System.in);
    private ArrayList<Course> courseArrayList= new ArrayList();

    public void addCourse (){
        System.out.print("Enter Program: ");
        String program = scan.next();
        System.out.print("Enter Course Name: ");
        String name = scan.next();
        System.out.print("Enter Course Code: ");
        int courseCode = scan.nextInt();
        courseArrayList.add(new Course(courseCode, name, program));
}
    public void displayAll(){
        if (courseArrayList.isEmpty()){
            System.out.println("-==Course is Empty==-");
        } else {
            System.out.println(courseArrayList);
        }
    }


    public void updateCourse (int courseCode){
        for (int i = 0; i < courseArrayList.size(); i++){
            if(courseArrayList.get(i).getId() == (courseCode)){
                System.out.print("Enter Program: ");
                String program = scan.next();
                System.out.print("Enter Course Name: ");
                String name = scan.next();
                courseArrayList.set(i, new Course(courseCode, name, program));
                System.out.println("Course Successfully Updated!");
                break;
            }
        }
    }
    public String removeCourse (int courseCode){
        for (int i = 0; i < courseArrayList.size(); i++){
            if(courseArrayList.get(i).getId() == (courseCode)){
            courseArrayList.remove(i);
            return "Successfully Deleted";
            }
        }
        return "Error";
    }
}
