package com.ncu.School_LMS.Enrollment.models;

public class Registration {
    private String studentRollNumber;
    private String courseId;


    public Registration() {
    }
    public Registration(String rollNumber, String courseId) {
        this.studentRollNumber = rollNumber;
        this.courseId = courseId;
    }
     

    // Getters
    public String getStudentRollNumber() {
        return studentRollNumber;
    }

    public String getCourseId() {
        return courseId;
    }

    // Setters
    public void setStudentRollNumber(String studentRollNumber) {
        this.studentRollNumber = studentRollNumber;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }
}
