package org.example.service;

import org.example.model.Department;
import org.example.model.Section;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class EnrollmentServiceImplTest {
    private StudentRegistrationimpl sRegis;
    private EnrollmentServiceImpl eService;
    @BeforeEach
    void setUp(){

        sRegis = new StudentRegistrationimpl();
        eService = new EnrollmentServiceImpl(sRegis);
        eService.addDepartment(new Department("College of Information Technology and Engineering", "CITE"));
        eService.addSection (new Section (1001, "IT2C", 2, "CITE"));
        sRegis.addStudent(1001, "Alice", "BSIT");
        sRegis.addStudent(1002, "Bob", "BSIT");
        sRegis.addStudent(1003, "Charlie", "BSIT");

    }
    @Test
    public void testEnrollStudent_SectionIsFull_FailsToEnroll() {
        eService.enrollStudentInSection(1001, 1001);
        eService.enrollStudentInSection(1002, 1001);

        // 2. ACT: Try to add a 3rd student to a section that only holds 2
        boolean isEnrolled = eService.enrollStudentInSection(1003, 1001);

        // 3. ASSERT: Verify the enrollment was rejected
        assertFalse(isEnrolled, "The system allowed a student to enroll in a full section!");
    }
}