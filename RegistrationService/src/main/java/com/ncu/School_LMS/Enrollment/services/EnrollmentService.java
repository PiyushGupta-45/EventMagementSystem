package com.ncu.School_LMS.Enrollment.services;

import java.util.ArrayList;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ncu.School_LMS.Enrollment.dto.EnrollmentDto;
import com.ncu.School_LMS.Enrollment.irepository.EnrollmentRepository;
import com.ncu.School_LMS.Enrollment.models.Registration;


@Service
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final ModelMapper modelMapper;

    @Autowired
    public EnrollmentService(EnrollmentRepository enrollmentRepository, ModelMapper modelMapper) {
        this.enrollmentRepository = enrollmentRepository;
        this.modelMapper = modelMapper;
    }

    public List<EnrollmentDto> getAllEnrollments() {
        List<Registration> enrollments = enrollmentRepository.getAllEnrollments();
        List<EnrollmentDto> enrollmentDtos = new ArrayList<>();
        for (Registration registration : enrollments) {
            enrollmentDtos.add(modelMapper.map(registration, EnrollmentDto.class));
        }
        return enrollmentDtos;
    }

    public List<EnrollmentDto> getEnrollmentByRollNumber(String rollNumber) {
        List<Registration> enrollments = enrollmentRepository.getEnrollmentByRollNumber(rollNumber);
        List<EnrollmentDto> enrollmentDtos = new ArrayList<>();
        for (Registration registration : enrollments) {
            enrollmentDtos.add(modelMapper.map(registration, EnrollmentDto.class));
        }
        return enrollmentDtos; // returns [] if no results
    }

    public List<EnrollmentDto> getEnrollmentByCourseId(String courseId) {
        List<Registration> enrollments = enrollmentRepository.getEnrollmentByCourseId(courseId);
        List<EnrollmentDto> enrollmentDtos = new ArrayList<>();
        for (Registration registration : enrollments) {
            enrollmentDtos.add(modelMapper.map(registration, EnrollmentDto.class));
        }
        return enrollmentDtos;
    }

  public void addEnrollment(List<EnrollmentDto> enrollmentdto) 
    {
        for (EnrollmentDto dto : enrollmentdto) 
        {
            enrollmentRepository.addEnrollment(modelMapper.map(dto,
             Registration.class));
        }
    }

    public void deleteEnrollmentByRollNumber(String rollNumber) {
        enrollmentRepository.deleteEnrollmentByRollNumber(rollNumber);
    }
}
