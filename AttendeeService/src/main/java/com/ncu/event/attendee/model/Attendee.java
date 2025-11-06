package com.ncu.event.attendee.model;

import java.util.List;

public class Attendee {
    
    String studentName;
    String studentId;
       List<String> courses;

    public Attendee(){}

    public Attendee(String studentId, String studentName, List<String> courses){
        this.studentId = studentId;
        this.studentName = studentName;
        this.courses = courses;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public List<String> getCourses() {
        return courses;
    }

    public void setCourses(List<String> courses) {
        this.courses = courses;
    }

}