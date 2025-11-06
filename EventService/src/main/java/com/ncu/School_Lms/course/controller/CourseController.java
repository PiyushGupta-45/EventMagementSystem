package com.ncu.School_Lms.course.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ncu.School_Lms.course.dto.CourseDto;
import com.ncu.School_Lms.course.services.CourseService;

import org.springframework.web.bind.annotation.RequestBody;

import java.util.*;
    
@SuppressWarnings("unused")
@RequestMapping("/courses")
@RestController
public class CourseController 
{
    CourseService _CourseService;

    @Autowired
    CourseController(CourseService courseService)
    {
        this._CourseService = courseService;
    }
    @GetMapping(path = "/allcourses")
    public List<CourseDto> getAllCourses() 
    {
        return _CourseService.GetAllCourses();
    }


@GetMapping(path = "/event/{courseid}")
public String getCourseNameById(@PathVariable("courseid") String courseid) {
    return _CourseService.GetCourseNameById(courseid);
}

    @GetMapping(path = "/event/courseid/{coursename}")
    public String getCourseIdByName(@PathVariable("coursename") String coursename)
    {
        return _CourseService.GetCourseIdByName(coursename);
    }

    @GetMapping(path = "/event")
    public CourseDto getCourseByName(@RequestParam("coursename") String coursename)
    {
        return _CourseService.GetCourseByName(coursename);
    }

    @PostMapping("/event")
    public CourseDto addCourse(@RequestBody CourseDto event) 
    {
        _CourseService.AddCourse(event);
        return event;
    }

}