package com.ncu.event.teacher.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.ncu.event.teacher.dto.TeacherDto;
import com.ncu.event.teacher.irepository.ITeacherRepository;
import com.ncu.event.teacher.model.Organizer;

import java.util.*;

@Service(value="TeacherService")
public class TeacherService {

    private final ITeacherRepository _TeacherRepository;
    private final ModelMapper _ModelMapper;

    @Autowired
   public  TeacherService(ITeacherRepository teacherRepository,ModelMapper modelMapper){
        this._TeacherRepository = teacherRepository;
        this._ModelMapper = modelMapper;   //not a bean class so we have to take care of it
    }
    public List<TeacherDto> getAllTeacher(){

        List<Organizer> teachers = _TeacherRepository.getAllTeacher();
        List<TeacherDto> teacherDtos = new ArrayList<>();
        for(Organizer t : teachers){
           TeacherDto dto = _ModelMapper.map(t,TeacherDto.class);
           teacherDtos.add(dto);
        }

        return teacherDtos;
    }
 
    public TeacherDto getTeacherById(String teacherId){
       Organizer t = _TeacherRepository.getTeacherById(teacherId);
       TeacherDto dto = _ModelMapper.map(t,TeacherDto.class);
       return dto;
    }

    public TeacherDto addTeacher(TeacherDto teacherDto){
        Organizer organizer = _ModelMapper.map(teacherDto,Organizer.class);
        _TeacherRepository.addTeacher(organizer);

        return teacherDto;  //return void also
    }

}
