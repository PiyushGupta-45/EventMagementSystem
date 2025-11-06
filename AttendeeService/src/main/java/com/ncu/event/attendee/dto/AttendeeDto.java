package com.ncu.event.attendee.dto;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.*;

public class AttendeeDto {

    private String studentId;   // s101, s102
    @JsonProperty("studentname")
    private String studentName; // random attendee, random student2
     private List<String> courses; 

    public AttendeeDto() {
    }

public AttendeeDto(String studentId, String studentName, List<String> courses) {
    this.studentId = studentId;
    this.studentName = studentName;
    this.courses = courses;
}


    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public List<String> getCourses() {
        return courses;
    }

    public void setCourses(List<String> courses) {
        this.courses = courses;
    }
}
