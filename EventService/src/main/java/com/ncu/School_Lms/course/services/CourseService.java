package com.ncu.School_Lms.course.services;

import java.util.ArrayList;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;  // adjust if needed

import com.ncu.School_Lms.course.dto.CourseDto;
import com.ncu.School_Lms.course.irepository.ICourseRepository;
import com.ncu.School_Lms.course.models.CourseModel;

@Service(value = "CourseService")
public class CourseService {

    ICourseRepository _CourseRepository;
    ModelMapper _ModelMapper;
     final RestClient _EnrollmentRestClient;

    @Autowired
     CourseService(ICourseRepository courseRepository, ModelMapper modelMapper, RestClient.Builder restClientBuilder) {
        this._CourseRepository = courseRepository;
        this._ModelMapper = modelMapper;
        
         
            _EnrollmentRestClient = restClientBuilder.baseUrl("http://localhost:9007/enrollments").build();
        
    }

    public CourseDto GetCourseById(String courseId) {
        CourseModel event = _CourseRepository.GetCourseById(courseId);
        return _ModelMapper.map(event, CourseDto.class);
    }

    public String GetCourseNameById(String courseId) {
        return  _CourseRepository.GetCourseNameById(courseId);
    }

    public String GetCourseIdByName(String courseName) {
        String id = _CourseRepository.GetCourseIdByName(courseName);
        return (id != null) ? id.toLowerCase() : null;
    }

    public CourseDto GetCourseByName(String courseName) {
        CourseModel event = _CourseRepository.GetCourseByName(courseName);
        return _ModelMapper.map(event, CourseDto.class);
    }

    public List<CourseDto> GetAllCourses() {
        List<CourseModel> courses = _CourseRepository.GetAllCourses();
        List<CourseDto> courseDtos = new ArrayList<>();
        for (CourseModel event : courses) {
            courseDtos.add(_ModelMapper.map(event, CourseDto.class));
        }
        return courseDtos;
    }

    public CourseDto AddCourse(CourseDto coursedto) {
        CourseModel event = _ModelMapper.map(coursedto, CourseModel.class);
        _CourseRepository.AddCourse(event);
        return coursedto;
    }
}