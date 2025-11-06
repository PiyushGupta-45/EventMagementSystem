package com.ncu.event.teacher.repository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.ncu.event.teacher.irepository.ITeacherRepository;
import com.ncu.event.teacher.model.Organizer;

import java.util.List;

@Repository(value = "TeacherRepository")  //A bean class that can be injected in any other class
public class TeacherRepository implements ITeacherRepository {

    JdbcTemplate _JdbcTemplate;  //jdbc object

    @Autowired
    TeacherRepository(JdbcTemplate jdbcTemplate){
        this._JdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Organizer> getAllTeacher(){

        List<Organizer> teachers;
        String sql = "Select* from organizer";
        try{
            teachers = _JdbcTemplate.query(sql,new TeacherRowMapper());  //map teachers in result set into our model

        }catch(Exception e){
            System.out.println("Error fetching the teachers: "+ e.getMessage());
            return null;
        }
        return teachers;
    }

    @Override
    public Organizer getTeacherById(String teacherId){
    String sql = "select * from organizer where t_id = ?";
    try{
        Organizer t = _JdbcTemplate.queryForObject(sql, new TeacherRowMapper(),teacherId);
        return t;
    }catch(Exception e){
    
        System.out.println("Error fetching organizer for organizer id: " + teacherId + e.getMessage());
    }
    return null;
    }

    @Override
    public Organizer addTeacher(Organizer organizer){

        int count = getTeacherCount();
        String teacherId = "t" + (count + 100 + 1);
        organizer.set_TeacherId(teacherId);

        String sql = "insert into organizer (t_id,t_name) values (?,?)";
        _JdbcTemplate.update(sql,
        organizer.get_TeacherId(),
        organizer.get_TeacherName()
        );
        return organizer;
    }

    int getTeacherCount(){
        String sql = "select count(*) from organizer";
        return _JdbcTemplate.queryForObject(sql,Integer.class);
    }
}
