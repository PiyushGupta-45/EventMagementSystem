package com.ncu.School_Lms.course.repository;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.ncu.School_Lms.course.models.CourseModel;

public class CourseRowMapper implements RowMapper<CourseModel> {

    @Override
    public CourseModel mapRow(ResultSet rs, int rowNum) throws SQLException {

        if(rs == null)
        {
            return null;
        }

        String courseId = rs.getString("c_id");
        String courseName = rs.getString("c_name");
        int credits = rs.getInt("credit");
        return new CourseModel(courseId, courseName, credits);
    }

}