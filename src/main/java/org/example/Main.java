package org.example;
import org.example.model.Instructor;
import org.example.model.Student;
import org.example.service.*;
import org.example.model.CampusRegistrar;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
// + public | - private | # protected | ~ package private
    Scanner scan = new Scanner(System.in);
        StudentRegistrationimpl sRegis = new StudentRegistrationimpl();

        EnrollmentServiceImpl eService =
                new EnrollmentServiceImpl(sRegis);

        InstructorRegisImpl iRegis =
                new InstructorRegisImpl(eService.getAllSections());

        CampusRegistrar campusRegistrar = new CampusRegistrar(
                sRegis,
                new CourseRegistrationImpl(),
                iRegis,
                eService,
                new TuitionFeePaymentImpl()
        );
        Student s = new Student();
        Instructor i = new Instructor();
        boolean end = false;
        do {
            System.out.print("\n[1] = Course\n[2] = Student\n[3] = Instructor \n[4] = Department \n[5] = Enrollment \n[6] = Payment \n[7] = Exit\nChoice: ");
            int start = scan.nextInt();
            int choice;

            switch (start) {
                case 1:
                    boolean back = false;
                    while (!back) {
                        System.out.print("\n[1] Save Course \n[2] Display Course \n[3] Update Course \n[4] Remove Course" +
                                "\n[5] Back \nEnter Choice: ");
                        choice = scan.nextInt();
                        switch (choice) {
                            case 1:
                                campusRegistrar.addCourse();
                                break;
                            case 2:
                                campusRegistrar.displayCourses();
                                break;
                            case 3:
                                System.out.print("Enter Course ID: ");
                                String courseCode = scan.next();
                                campusRegistrar.updateCourse(courseCode);
                                break;
                            case 4:
                                System.out.print("Enter Course ID: ");
                                courseCode = scan.next();
                                campusRegistrar.removeCourse(courseCode);
                                break;
                            case 5:
                                back = true;
                                break;
                        }
                    }
                    break;

                case 2:
                    back = false;
                    while (!back) {
                        System.out.print("\n[1] Save Student \n[2] Display Student \n[3] Update Student \n[4] Remove Student \n[5] Show Main task\n[6]Back\nEnter Choice: ");
                        choice = scan.nextInt();
                        switch (choice) {
                            case 1:
                                System.out.print("Enter Student ID: ");
                                int id = scan.nextInt();
                                System.out.print("Enter Student Name: ");
                                String name = scan.next();
                                System.out.print("Enter Student Program: ");
                                String program = scan.next();
                                campusRegistrar.addStudent(id, name, program);
                                break;
                            case 2:
                                campusRegistrar.displayStudents();
                                break;
                            case 3:
                                System.out.print("Enter Student ID: ");
                                int ID = scan.nextInt();
                                campusRegistrar.updateStudent(ID);
                                break;
                            case 4:
                                System.out.print("Enter Student ID: ");
                                ID = scan.nextInt();
                                campusRegistrar.removeStudent(ID);
                                break;
                            case 5:
                                s.mainTask();
                            case 6:
                                back = true;
                                break;
                        }
                    }
                    break;

                case 3:
                    back = false;
                    while (!back) {
                        System.out.print("\n[1] Save Instructor \n[2] Display Instructor \n[3] Update Instructor \n[4] Remove Instructor \n[5] Assign Instructor\n[6] Show Instructor Details\n[7] Show Main Task\n[8] Exit\nEnter Choice: ");
                        choice = scan.nextInt();
                        switch (choice) {
                            case 1:
                                campusRegistrar.addInstructor();
                                break;
                            case 2:
                                campusRegistrar.displayInstructors();
                                break;
                            case 3:
                                System.out.print("Enter Instructor ID: ");
                                int ID = scan.nextInt();
                                campusRegistrar.updateInstructor(ID);
                                break;
                            case 4:
                                System.out.print("Enter Instructor ID: ");
                                ID = scan.nextInt();
                                campusRegistrar.removeInstructor(ID);
                                break;
                            case 5:
                                System.out.println("-==Assign Instructor to Section==-");
                                System.out.print("Enter Instructor ID: ");
                                int instructorId = scan.nextInt();
                                System.out.print("Enter Section Code: ");
                                int code = scan.nextInt();
                                campusRegistrar.assignInstuctor(instructorId, code);
                                break;
                            case 6:
                                System.out.print("Enter Instructor ID: ");
                                instructorId = scan.nextInt();
                                campusRegistrar.instructordetails(instructorId);
                                break;
                            case 7:
                                i.mainTask();
                                break;
                            case 8:
                                back = true;
                                break;
                        }
                    }
                    break;
                case 4:
                    back = false;
                    while (!back) {
                        System.out.println("\n[1] Add Department \n[2] Add Section \n[3] View All Departments \n[4] View Specific Department\n[5] Back\nEnter Choice: ");
                        choice = scan.nextInt();
                        switch (choice){
                            case 1:
                                campusRegistrar.addDepartment();
                                break;
                            case 2:
                                campusRegistrar.addSection();
                                break;
                            case 3:
                                campusRegistrar.viewDepartmentHierarchy();
                                break;
                            case 4:
                                System.out.print("Enter Department ID: ");
                                String deptID = scan.next();
                                campusRegistrar.viewSpecificDepartmentHierarchy(deptID);
                                break;
                            case 5:
                                back = true;
                                break;
                        }
                    }
                    break;
                case 5:
                    back = false;
                    while (!back){
                        System.out.print("\n[1] Enroll Student to Section \n[2] Back\nEnter Choice: ");
                        choice = scan.nextInt();
                        switch (choice){
                            case 1:
                                System.out.println("Enter Student ID: ");
                                int id = scan.nextInt();
                                System.out.println("Enter Section Code: ");
                                int code = scan.nextInt();
                                campusRegistrar.enrollStudentinSection(id, code);
                                break;
                            case 2:
                                back = true;
                                break;
                        }
                    }
                    break;
                case 6:
                    back = false;
                    while (!back) {
                        System.out.print("\n[1] Calculate Student Tuition \n[2] Make Payment \n[3] View Remaining Balance \n[4] View Payment Status\n[5] Back\nEnter Choice: ");
                        choice = scan.nextInt();
                        switch (choice){
                            case 1:
                                System.out.print("Enter Student ID: ");
                                int id = scan.nextInt();
                                System.out.print("Enter Student's total Units: ");
                                int unit = scan.nextInt();
                                System.out.print("Enter Discount Rate: ");
                                double discountRate = scan.nextDouble();
                                campusRegistrar.initializeTuition(id, unit, discountRate);
                                break;
                            case 2:
                                System.out.print("Enter Student ID: ");
                                id = scan.nextInt();
                                System.out.print("Enter Amount to be Paid: ");
                                double amount = scan.nextDouble();
                                campusRegistrar.makePayment(id, amount);
                                break;
                            case 3:
                                System.out.print("Enter Student ID: ");
                                id = scan.nextInt();
                                campusRegistrar.getRemainingBalance(id);
                                break;
                            case 4:
                                System.out.print("Enter Student ID: ");
                                id = scan.nextInt();
                                campusRegistrar.showPaymentStatus(id);
                                break;
                            case 5:
                                back = true;
                                break;
                        }
                    }
                    break;
                case 7:
                    System.out.println("Are you sure you want to exti the code? \nAnswer(0/1): ");
                    int ender = scan.nextInt();
                    if(ender == 0){
                        end = true;
                    }
            }
        } while (!end);
      }
    }


