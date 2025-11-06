package com.ncu.School_LMS.Enrollment.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class EnrollmentDto {
    @JsonProperty("studentRollNumber")  // must match JSON exactly
    private String studentRollNumber;

    @JsonProperty("courseId")           // must match JSON exactly
    private String courseId;

    public EnrollmentDto() {}

    public EnrollmentDto(String studentRollNumber, String courseId) {
        this.studentRollNumber = studentRollNumber;
        this.courseId = courseId;
    }

    public String getStudentRollNumber() {
        return studentRollNumber;
    }

    public void setStudentRollNumber(String studentRollNumber) {
        this.studentRollNumber = studentRollNumber;
    }

    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }
}
