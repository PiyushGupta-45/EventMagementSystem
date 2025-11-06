package com.ncu.School_Lms.course.models;

public class CourseModel {

    String courseName;
    int credit;
    String courseId;
    
        public CourseModel() 
    {
        // Default constructor
    }

    public CourseModel(String courseId, String courseName, Integer credit) 
    {
        this.courseId = courseId;
        this.courseName = courseName;
        this.credit = credit;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public int getCredit() {
        return credit;
    }

    public void setCredit(int credit) {
        this.credit = credit;
    }

    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }
}
  