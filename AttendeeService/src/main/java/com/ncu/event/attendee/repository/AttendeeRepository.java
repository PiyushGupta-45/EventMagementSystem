package com.ncu.event.attendee.repository;

import com.ncu.event.attendee.irepository.IAttendeeRepository;
import com.ncu.event.attendee.model.Attendee;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository(value = "AttendeeRepository")  // A bean class that can be injected in any other class
public class AttendeeRepository implements IAttendeeRepository {

    JdbcTemplate _JdbcTemplate;  // jdbc object

    @Autowired
    AttendeeRepository(JdbcTemplate jdbcTemplate){
        this._JdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Attendee> getAllStudent(){

        List<Attendee> attendees;
        String sql = "SELECT * FROM attendee";
        try{
            attendees = _JdbcTemplate.query(sql, new AttendeeRowMapper());  // map attendees in result set into our model
        }catch(Exception e){
            System.out.println("Error fetching the attendees: "+ e.getMessage());
            return null;
        }
        return attendees;
    }

    @Override
    public Attendee getStudentById(String studentId){
        String sql = "SELECT * FROM attendee WHERE s_id = ?";
        try{
            Attendee s = _JdbcTemplate.queryForObject(sql, new AttendeeRowMapper(), studentId);
            return s;
        }catch(Exception e){
            System.out.println("Error fetching attendee for attendee id: " + studentId + e.getMessage());
        }
        return null;
    }

    @Override
    public Attendee addStudent(Attendee attendee){

        int count = getStudentCount();
        String studentId = "s" + (count + 100 + 1);
        attendee.setStudentId(studentId);

        String sql = "INSERT INTO attendee (s_id, s_name) VALUES (?, ?)";
        _JdbcTemplate.update(sql,
            attendee.getStudentId(),
            attendee.getStudentName()
        );
        return attendee;
    }

    @Override
    public Integer getStudentCount(){
        String sql = "SELECT COUNT(*) FROM attendee";
        return _JdbcTemplate.queryForObject(sql, Integer.class);
    }
}
