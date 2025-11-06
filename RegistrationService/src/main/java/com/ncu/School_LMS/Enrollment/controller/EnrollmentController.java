package com.ncu.School_LMS.Enrollment.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ncu.School_LMS.Enrollment.dto.EnrollmentDto;
import com.ncu.School_LMS.Enrollment.services.EnrollmentService;


@RestController
@RequestMapping("/enrollments")
public class EnrollmentController {

    private final EnrollmentService _EnrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this._EnrollmentService = enrollmentService;
    }

@GetMapping(path = "/all")
public List<EnrollmentDto> getAllEnrollments() 
{
    try
    {
        return _EnrollmentService.getAllEnrollments();
    }
    catch (Exception e)
    {
        System.out.println("Error fetching enrollments: " + e.getMessage());
        throw new RuntimeException("Error fetching enrollments", e);
    }
}



@GetMapping("/rollnumber/{rollNumber}")
public List<EnrollmentDto> getEnrollmentByRollNumber(@PathVariable String rollNumber) {
    try {
        List<EnrollmentDto> enrollments = _EnrollmentService.getEnrollmentByRollNumber(rollNumber);
        if (enrollments.isEmpty()) {
            throw new RuntimeException("No enrollments found for roll number: " + rollNumber);
        }
        return enrollments;
    } catch (Exception e) {
        System.err.println("Error in enrollmentservice: " + e.getMessage());
        e.printStackTrace(); // full error in console
        throw new RuntimeException("EnrollmentService Error: " + e.getMessage(), e);
    }
}




    @GetMapping("/courseid/{courseId}")
    public ResponseEntity<List<EnrollmentDto>> getEnrollmentByCourseId(
            @PathVariable String courseId) {
        try {
            List<EnrollmentDto> enrollments = _EnrollmentService.getEnrollmentByCourseId(courseId);
            if (enrollments.isEmpty()) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(enrollments);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .build();
        }
    }

      @PostMapping("/registration")
    public void addEnrollment(@RequestBody List<EnrollmentDto> registration) 
    {
        try
        {
            _EnrollmentService.addEnrollment(registration);
        }
        catch (Exception e)
        {
            System.out.println("Error adding registration: " + e.getMessage());
            throw new RuntimeException("Error adding registration", e);
        }
    }

    @DeleteMapping("/{rollNumber}")
    public ResponseEntity<String> deleteEnrollmentByRollNumber(@PathVariable String rollNumber) {
        try {
            _EnrollmentService.deleteEnrollmentByRollNumber(rollNumber);
            return ResponseEntity.ok("Registration deleted successfully.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error deleting registration: " + e.getMessage());
        }
    }
}
