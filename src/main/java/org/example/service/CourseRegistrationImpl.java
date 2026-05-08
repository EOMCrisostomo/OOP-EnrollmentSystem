package org.example.service;
import org.example.model.Course;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CourseRegistrationImpl implements CourseRegistration{
    Scanner scan = new Scanner(System.in);
    private ArrayList<Course> courses = new ArrayList();

    public void addCourse (){
        System.out.print("Enter Course Code: ");
        String courseCode = scan.nextLine();
        for (Course c : courses){
            if(c.getCourseCode().equalsIgnoreCase(courseCode)){
                System.out.print("Course ID [" + courseCode + "] Already exists");
                return;
            }
        }
        System.out.print("Enter Program: ");
        String program = scan.nextLine();
        System.out.print("Enter Course Name: ");
        String name = scan.nextLine();
        System.out.print("Enter Course Units: ");
        int units = scan.nextInt();
        courses.add(new Course(courseCode, name, program, units));
        System.out.println("Course Successfully Added! \n" + courses);
}
    public void displayAll(){
        if (courses.isEmpty()){
            System.out.println("-==Course is Empty==-");
        } else {
            for (Course c : courses) {
                System.out.println(" " + c);
            }
        }
    }


    public void updateCourse (String courseCode){
        Course course = findById(courseCode);
            if(course == null){
                System.out.print("Course ID [" + courseCode + "] not Found");
                return;
            }try {
                System.out.print("Enter Program: ");
                String program = scan.next();
                System.out.print("Enter Course Name: ");
                String name = scan.next();
                scan.next();
                System.out.println("Enter Course Units: ");
                int units = scan.nextInt();
                course.setCourseName(name);
                course.setProgram(program);
                course.setUnits(units);
                System.out.println("Course Updated Successfully\n" + course);
        } catch (Exception e){
            System.out.println("Invalid Input!");
        }
    }
    public boolean removeCourse (String courseCode){
        Course course = findById(courseCode);
        if (course != null){
            courses.remove(course);
            System.out.println("Successfully removed Course [" + courseCode + "]");
            return true;
        }
        System.out.println("Course code [" + courseCode + "] not found");
        return false;
    }

    @Override
    public List<Course> getAllCourses() {
        return new ArrayList<>(courses);
    }

    @Override
    public Course findById(String id) {
        for (Course c : courses){
            if(c.getCourseCode().equalsIgnoreCase(id)) return c;
        }
        return null;
    }
}
