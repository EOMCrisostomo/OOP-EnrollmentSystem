package org.example.model;
import org.example.model.Student;
import org.example.service.CourseRegistration;
import org.example.service.StudentRegistration;

public class CampusRegistrar {
    private StudentRegistration registration;
    private CourseRegistration courseRegistration;

    public CampusRegistrar(StudentRegistration registration, CourseRegistration courseRegistration){
        this.registration = registration;
        this.courseRegistration = courseRegistration;
    }

    public String addStudent(){
        registration.addStudent();
        return "Success";
    }

    public void displayStudents(){
        registration.displayAll();
    }

    public void updateStudent(int id){
        registration.updateStudent(id);
    }

    public String removeStudent(int id){
        registration.removeStudent(id);
        return "Removed Student";
    }


    public String addCourse(){
        courseRegistration.addCourse();
        return "Success";
    }

    public void displayCourses(){
        courseRegistration.displayAll();
    }

    public void updateCourse(int id){
        courseRegistration.updateCourse(id);
    }

    public String removeCourse(int id){
        courseRegistration.removeCourse(id);
        return "Removed Course";
    }
}
