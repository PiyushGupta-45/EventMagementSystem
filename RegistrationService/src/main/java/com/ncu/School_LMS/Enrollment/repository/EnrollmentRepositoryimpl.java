package com.ncu.School_LMS.Enrollment.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import com.ncu.School_LMS.Enrollment.irepository.EnrollmentRepository;
import com.ncu.School_LMS.Enrollment.models.Registration;

@Repository
public class EnrollmentRepositoryimpl implements EnrollmentRepository {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public EnrollmentRepositoryimpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Registration> getAllEnrollments() {
        try {
            String sql = "SELECT s_id, c_id FROM registration";
            return jdbcTemplate.query(sql, new EnrollmentRowMapper());
        } catch (Exception e) {
            throw new RuntimeException("Error fetching enrollments", e);
        }
    }

    @Override
    public List<Registration> getEnrollmentByRollNumber(String rollNumber) {
        try {
            String sql = "SELECT s_id, c_id FROM registration WHERE s_id = ?";
            return jdbcTemplate.query(sql, new EnrollmentRowMapper(), rollNumber);
        } catch (Exception e) {
            throw new RuntimeException("Error fetching enrollments by roll number", e);
        }
    }

    @Override
    public List<Registration> getEnrollmentByCourseId(String courseId) {
        try {
            String sql = "SELECT s_id, c_id FROM registration WHERE c_id = ?";
            return jdbcTemplate.query(sql, new EnrollmentRowMapper(), courseId);
        } catch (Exception e) {
            throw new RuntimeException("Error fetching enrollments by event ID", e);
        }
    }
@Override
public void addEnrollment(Registration registration) {
    try {
        System.out.println("DEBUG: StudentRollNumber = " + registration.getStudentRollNumber());
        System.out.println("DEBUG: CourseId = " + registration.getCourseId());

        String sql = "INSERT INTO registration (s_id, c_id) VALUES (?, ?)";
        jdbcTemplate.update(sql, registration.getStudentRollNumber(), registration.getCourseId());
    } catch (Exception e) {
        throw new RuntimeException("Error adding registration", e);
    }
}



    @Override
    public void deleteEnrollmentByRollNumber(String rollNumber) {
        try {
            String sql = "DELETE FROM registration WHERE s_id = ?";
            jdbcTemplate.update(sql, rollNumber);
        } catch (Exception e) {
            throw new RuntimeException("Error deleting registration", e);
        }
    }
}
