package com.ncu.School_Lms.course.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CourseDto {

    @JsonProperty("coursename")
    private String courseName;

    @JsonProperty("credits")
    private int credit;

    public CourseDto() {}

    public CourseDto(String courseName, int credit) {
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
}
