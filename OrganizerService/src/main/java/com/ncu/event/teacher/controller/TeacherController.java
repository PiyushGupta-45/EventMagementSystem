package com.ncu.event.teacher.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ncu.event.teacher.dto.TeacherDto;
import com.ncu.event.teacher.service.TeacherService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.*;

@RequestMapping("/teachers")
@RestController  //already a bean class
public class TeacherController{

    private final TeacherService _TeacherService;

    @Autowired
    TeacherController(TeacherService teacherService){
        this._TeacherService = teacherService;
    }

     @GetMapping(path = "/allteachers")
     public List<TeacherDto> getAllTeachers() {
    
      return _TeacherService.getAllTeacher() ;
    }

    @GetMapping(path="/teachers/{teacherId}")
    public TeacherDto getTeacherById(@PathVariable("teacherId") String teacherId){
    return _TeacherService.getTeacherById(teacherId);
    }

    @PostMapping(path= "/organizer")
    public TeacherDto addTeacher(@RequestBody TeacherDto teacherDto){
   
        return _TeacherService.addTeacher(teacherDto);
    } 



    }

