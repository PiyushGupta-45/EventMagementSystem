package com.ncu.event.attendee.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.ncu.event.attendee.service.AttendeeService;
import com.ncu.event.attendee.dto.AttendeeDto;

import java.util.*;

@RequestMapping("/attendees")
@RestController  // already a bean class
public class AttendeeController {

    private final AttendeeService _StudentService;

    @Autowired
    AttendeeController(AttendeeService studentService){
        this._StudentService = studentService;
    }

    @GetMapping(path = "/allstudents")
    public List<AttendeeDto> getAllStudents() {
        return _StudentService.getAllStudent();
    }

    @GetMapping(path="/attendees/{studentId}")
    public AttendeeDto getStudentById(@PathVariable("studentId") String studentId){
        return _StudentService.getStudentById(studentId);
    }

     @PostMapping("/attendee")
    public String AddStudent(@RequestBody AttendeeDto attendee) 
    {
        try
        {
            String rollnumber = _StudentService.addStudent(attendee);
            return rollnumber;
        }
        catch (Exception e)
        {
            System.out.println("Error adding attendee: " + e.getMessage());
            throw new RuntimeException("Error adding attendee", e);
        }
    }


    @GetMapping(path = "/nextpage")
    public Map<String, Object> getNextPage(
        @RequestParam(name = "page", required = false) Integer page,
        @RequestParam(name = "size", required = false) Integer size,
        @RequestParam(name = "start", required = false) Integer start,
        @RequestParam(name = "end", required = false) Integer end) {
        return _StudentService.getStudentsPage(page, size, start, end);
    }

}
