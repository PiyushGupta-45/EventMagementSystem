package com.ncu.School_LMS.Enrollment.irepository;

import java.util.List;
import com.ncu.School_LMS.Enrollment.models.Registration;


public interface EnrollmentRepository {
    List<Registration> getAllEnrollments();
    List<Registration> getEnrollmentByRollNumber(String rollNumber);
    List<Registration> getEnrollmentByCourseId(String courseId);
    void addEnrollment(Registration registration);
    void deleteEnrollmentByRollNumber(String rollNumber);
}
