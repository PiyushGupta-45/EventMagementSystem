package com.ncu.School_Lms.course.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.ncu.School_Lms.course.irepository.ICourseRepository;
import com.ncu.School_Lms.course.models.CourseModel;

@Repository("CourseRepositoryImpl")
public class CourseRepositoryImpl implements ICourseRepository {

    private final JdbcTemplate _JdbcTemplate;

    @Autowired
    public CourseRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this._JdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<CourseModel> GetAllCourses() {
        try {
            return _JdbcTemplate.query("SELECT * FROM event", new CourseRowMapper());
        } catch (Exception e) {
            System.out.println("Error fetching courses: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    @Override
    public CourseModel GetCourseById(String courseId) {
        if (courseId == null || courseId.isBlank()) return null;
        courseId = courseId.trim();

        try {
            String query = "SELECT * FROM event WHERE c_id = ?";
            List<CourseModel> list = _JdbcTemplate.query(query, new CourseRowMapper(), courseId);
            return list.isEmpty() ? null : list.get(0);
        } catch (Exception e) {
            System.out.println("Error fetching event by ID: " + e.getMessage());
            return null;
        }
    }

    @Override
    public CourseModel GetCourseByName(String courseName) {
        if (courseName == null || courseName.isBlank()) return null;
        courseName = courseName.trim();

        try {
            String query = "SELECT * FROM event WHERE LOWER(c_name) = LOWER(?)";
            List<CourseModel> list = _JdbcTemplate.query(query, new CourseRowMapper(), courseName);
            return list.isEmpty() ? null : list.get(0);
        } catch (Exception e) {
            System.out.println("Error fetching event by name: " + e.getMessage());
            return null;
        }
    }

    @Override
    public CourseModel AddCourse(CourseModel event) {
        if (event == null || event.getCourseName() == null) return null;

        try {
            // Generate event ID
            String courseId = "C" + (GetCourseCount() + 100 + 1);
            event.setCourseId(courseId);

            String sql = "INSERT INTO event (c_id, c_name, credit) VALUES (?, ?, ?)";
            _JdbcTemplate.update(sql, event.getCourseId(), event.getCourseName(), event.getCredit());
            return event;
        } catch (Exception e) {
            System.out.println("Error adding event: " + e.getMessage());
            return null;
        }
    }

    @Override
    public Integer GetCourseCount() {
        try {
            String sql = "SELECT COUNT(*) FROM event";
            return _JdbcTemplate.queryForObject(sql, Integer.class);
        } catch (Exception e) {
            System.out.println("Error fetching event count: " + e.getMessage());
            return 0;
        }
    }

    @Override
    public String GetCourseNameById(String courseId) {
        if (courseId == null || courseId.isBlank()) return null;
        courseId = courseId.trim();

        try {
            return _JdbcTemplate.queryForObject(
                    "SELECT c_name FROM event WHERE c_id = ?", String.class, courseId);
        } catch (Exception e) {
            System.out.println("Error fetching event name by ID: " + e.getMessage());
            return null;
        }
    }

    @Override
    public String GetCourseIdByName(String courseName) {
        if (courseName == null || courseName.isBlank()) return null;
        courseName = courseName.trim();

        try {
            return _JdbcTemplate.queryForObject(
                    "SELECT c_id FROM event WHERE LOWER(c_name) = LOWER(?)", String.class, courseName);
        } catch (Exception e) {
            System.out.println("Error fetching event ID by name: " + e.getMessage());
            return null;
        }
    }
}
