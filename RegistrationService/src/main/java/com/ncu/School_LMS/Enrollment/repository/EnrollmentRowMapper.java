package com.ncu.School_LMS.Enrollment.repository;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;
import com.ncu.School_LMS.Enrollment.models.Registration;


public class EnrollmentRowMapper implements RowMapper<Registration> {

    @Override
    public Registration mapRow(ResultSet rs, int rowNum) throws SQLException {
        String studentRollNumber = rs.getString("s_id");  // column name must match DB
        String courseId = rs.getString("c_id");           // column name must match DB
        return new Registration(studentRollNumber, courseId);
    }
}
