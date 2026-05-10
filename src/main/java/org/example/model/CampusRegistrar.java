package org.example.model;
import org.example.service.CourseRegistration;
import org.example.service.StudentRegistration;
import org.example.service.TuitionFeePayment;
import org.example.service.InstructorRegis;
import org.example.service.EnrollmentService;

public class CampusRegistrar {
    private StudentRegistration registration;
    private CourseRegistration courseRegistration;
    private InstructorRegis iRegis;
    private TuitionFeePayment tPay;
    private EnrollmentService eService;

    public CampusRegistrar(StudentRegistration registration, CourseRegistration courseRegistration, InstructorRegis iRegis, EnrollmentService eService, TuitionFeePayment tPay){
        this.registration = registration;
        this.courseRegistration = courseRegistration;
        this.iRegis = iRegis;
        this.tPay = tPay;
        this.eService = eService;
    }
// Student
    public void addStudent(int id, String name, String program){
        registration.addStudent(id, name, program);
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

// Course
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

// Instructor
    public void addInstructor(){
        iRegis.addInstructor();
    }

    public void updateInstructor(int id){
        iRegis.updateInstructor(id);
    }

    public void assignInstuctor(int instructorId, int sectionCode) {
        iRegis.assignInstructor(instructorId, sectionCode);

    }
    public String removeInstructor(int id){
        iRegis.removeInstructor(id);
        return "Removed Course";
    }
    public void displayInstructors(){
        iRegis.displayAll();
    }
    public void instructordetails(int id){
        iRegis.getInstructorDetails(id);
    }
// Enrollement Service
    public boolean enrollStudentinSection(int id, int code){
        eService.enrollStudentInSection(id, code);
        return true;
    }
//    Department and Section
    public void viewDepartmentHierarchy(){
        eService.viewDepartmentHierarchy();
    }
    public void viewSpecificDepartmentHierarchy(String deptID){
        eService.viewSpecificDepartmentHierarchy(deptID);
    }
    public void addDepartment(){
        eService.addDepartment();
    }
    public void addSection(){
        eService.addSection();
    }

//    Payment
    public void initializeTuition(int studentId, int units, double discountRate){
        tPay.initializeTuition(studentId, units, discountRate);
    }
    public boolean makePayment(int studentId, double amount){
        tPay.makePayment(studentId, amount);
        return true;
    }
    public double getRemainingBalance(int studentId){
        return tPay.getRemainingBalance(studentId);
    }
    public void showPaymentStatus(int studentId){
        tPay.showPaymentStatus(studentId);
    }


}
