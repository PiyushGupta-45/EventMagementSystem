package com.ncu.event.teacher.dto;
import com.fasterxml.jackson.annotation.*;

public class TeacherDto {


    private String teacherId;   // t101, t102
    @JsonProperty("teachername")
    private String teacherName; // random guy, random guy2

    public TeacherDto() {
    }

    public TeacherDto(String teacherId, String teacherName) {
        this.teacherId = teacherId;
        this.teacherName = teacherName;
    }

    public String getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(String teacherId) {
        this.teacherId = teacherId;
    }

    public String getTeacherName() {
        return teacherName;
    }

    public void setTeacherName(String teacherName) {
        this.teacherName = teacherName;
    }
}
