package org.example.model;
import org.example.service.CourseRegistration;
import org.example.service.StudentRegistration;

public class CampusRegistrar {
    private StudentRegistration registration;
    private CourseRegistration courseRegistration;

    public CampusRegistrar(StudentRegistration registration, CourseRegistration courseRegistration){
        this.registration = registration;
        this.courseRegistration = courseRegistration;
    }

    public void addStudent(Student student){
        registration.addStudent();
    }

    public void displayStudents(){
        registration.displayAll();
    }

    public void updateStudent(int id){
        registration.updateStudent(id);
    }

    public Boolean removeStudent(int id){
        registration.removeStudent(id);
        return true;
    }


    public String addCourse(){
        courseRegistration.addCourse();
        return "Success";
    }

    public void displayCourses(){
        courseRegistration.displayAll();
    }

    public void updateCourse(String id){
        courseRegistration.updateCourse(id);
    }

    public String removeCourse(String id){
        courseRegistration.removeCourse(id);
        return "Removed Course";
    }
}
