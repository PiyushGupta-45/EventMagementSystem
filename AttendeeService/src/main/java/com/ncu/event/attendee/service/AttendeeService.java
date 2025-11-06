package com.ncu.event.attendee.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.stereotype.Service;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Scope;
import org.springframework.web.client.RestClient;

import com.ncu.event.attendee.dto.AttendeeDto;
import com.ncu.event.attendee.dto.EnrollmentDto;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;

import com.ncu.event.attendee.irepository.IAttendeeRepository;
import com.ncu.event.attendee.model.Attendee;

import java.util.*;

@Service(value="AttendeeService")
@Scope(value = BeanDefinition.SCOPE_SINGLETON)
public class AttendeeService {

    private final IAttendeeRepository _StudentRepository;
    private final ModelMapper _ModelMapper;

    private final RestClient _EnrollmentRestClient;
    private final RestClient _CourseRestClient;

    @org.springframework.beans.factory.annotation.Value("${com.ncu.college.pagination.size:100}")
    private int defaultPageSize;

    @Autowired
    public AttendeeService(IAttendeeRepository studentRepository, ModelMapper modelMapper,RestClient.Builder restClientBuilder){
        this._StudentRepository = studentRepository;
        this._ModelMapper = modelMapper;   //not a bean class so we have to take care of it

        _EnrollmentRestClient = restClientBuilder.baseUrl("http://localhost:8082/enrollments").build();
        _CourseRestClient = restClientBuilder.baseUrl("http://localhost:8083/courses").build();
    }

     public List<AttendeeDto> getAllStudent() 
    {
        List<Attendee> attendees = _StudentRepository.getAllStudent();
        List<AttendeeDto> studentDtos = new ArrayList<>();
        for (Attendee attendee : attendees)
        {
            List<EnrollmentDto> enrollments = 
            getEnrollmentByRollNumber(attendee.getStudentId());
            if (enrollments == null || enrollments.isEmpty()) 
            {
                continue; // Skip if no enrollments found
            }

            List<String> courses = new ArrayList<>();
            for (EnrollmentDto registration : enrollments)
            {
                String courseName = 
                getCourseNameById(registration.getCourseId());
                courses.add(courseName);
            }
            attendee.setCourses(courses);
            AttendeeDto sdto = _ModelMapper.map(attendee, AttendeeDto.class);
            studentDtos.add(sdto);
        }

        return studentDtos;
    }
 
    public Map<String, Object> getStudentsPage(Integer page, Integer size, Integer start, Integer end)
    {
        List<Attendee> allStudents = _StudentRepository.getAllStudent();
        if(allStudents == null) allStudents = Collections.emptyList();

        int totalElements = allStudents.size();
        int effectivePageSize = (size == null || size <= 0) ? defaultPageSize : size;

        if(start != null || end != null){
            int s = (start == null) ? 0 : Math.max(0, start);
            int e = (end == null) ? totalElements - 1 : Math.min(totalElements - 1, end);
            if(e < s){
                e = s - 1;
            }
            List<Attendee> window = (s <= e) ? allStudents.subList(s, e + 1) : Collections.emptyList();
            List<AttendeeDto> dtos = toDtos(window);

            Map<String, Object> resp = new LinkedHashMap<>();
            resp.put("page", null);
            resp.put("size", window.size());
            resp.put("totalPages", (int) Math.ceil((double) totalElements / Math.max(1, effectivePageSize)));
            resp.put("totalElements", totalElements);
            resp.put("attendees", dtos);
            return resp;
        }

        int pageIndex = (page == null || page < 0) ? 0 : page;
        int fromIndex = pageIndex * effectivePageSize;
        int toIndex = Math.min(fromIndex + effectivePageSize, totalElements);
        List<Attendee> pageItems = fromIndex >= totalElements ? Collections.emptyList() : allStudents.subList(fromIndex, toIndex);
        List<AttendeeDto> dtos = toDtos(pageItems);

        int totalPages = effectivePageSize == 0 ? 0 : (int)Math.ceil((double) totalElements / effectivePageSize);
        Map<String, Object> resp = new LinkedHashMap<>();
        resp.put("page", pageIndex);
        resp.put("size", effectivePageSize);
        resp.put("totalPages", totalPages);
        resp.put("totalElements", totalElements);
        resp.put("attendees", dtos);
        return resp;
    }

    private List<AttendeeDto> toDtos(List<Attendee> attendees){
        List<AttendeeDto> studentDtos = new ArrayList<>();
        for (Attendee attendee : attendees)
        {
            List<EnrollmentDto> enrollments = getEnrollmentByRollNumber(attendee.getStudentId());
            if (enrollments == null || enrollments.isEmpty()) {
                continue;
            }
            List<String> courses = new ArrayList<>();
            for (EnrollmentDto registration : enrollments) {
                String courseName = getCourseNameById(registration.getCourseId());
                courses.add(courseName);
            }
            attendee.setCourses(courses);
            AttendeeDto sdto = _ModelMapper.map(attendee, AttendeeDto.class);
            studentDtos.add(sdto);
        }
        return studentDtos;
    }
    public AttendeeDto getStudentById(String studentId){
       Attendee s = _StudentRepository.getStudentById(studentId);
       AttendeeDto dto = _ModelMapper.map(s, AttendeeDto.class);
       return dto;
    }

    public String addStudent(AttendeeDto studentDto){
        Attendee attendee = _ModelMapper.map(studentDto, Attendee.class);

        String rollNumber = "s" + (100 + _StudentRepository.getStudentCount() + 1);
        attendee.setStudentId(rollNumber);

        List<EnrollmentDto> enrollments = new ArrayList<>();
        for(String courseName: attendee.getCourses()){

            String courseId = getCourseIdByName(courseName);
            if(courseId == null){
                System.out.println("Bad Event name" + courseName);
                return null;
            }

            EnrollmentDto registration = new EnrollmentDto();
            registration.setStudentRollNumber(rollNumber);
            registration.setCourseId(courseId);
            enrollments.add(registration);
        }

        _StudentRepository.addStudent(attendee);
        addEnrollments(enrollments);
         return attendee.getStudentId();
        // return studentDto;  //return void also
    }

List<EnrollmentDto> getEnrollmentByRollNumber(String rollNumber ){
    return _EnrollmentRestClient.get()
        .uri("/rollnumber/{rollNumber}", rollNumber)
        .retrieve()
        .body(new ParameterizedTypeReference<List<EnrollmentDto>>(){ });
}

  String getCourseNameById(String courseId) {
    return _CourseRestClient.get()
        .uri("/event/{courseid}", courseId)
        .retrieve()
        .body(String.class);
}

  String getCourseIdByName(String courseName) 
    {
        try
        {
            return _CourseRestClient.get()
                        .uri("/event/courseid/{coursename}", courseName)
                        .retrieve()
                        .body(String.class);
        }
        catch (Exception e)
        {
            System.out.println("Error while fetching event ID: " + e.getMessage());
            return null; // or throw a custom exception
        }
    }

public void addEnrollments(List<EnrollmentDto> enrollmentDto)
    {
        try
        {
            _EnrollmentRestClient.post()
                    .uri("/registration")
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(enrollmentDto)
                    .retrieve()
                    .body(Void.class);
        }
        catch (Exception e)
        {
            System.out.println("Error while adding registration: " + e.getMessage());
        }
    }

}


