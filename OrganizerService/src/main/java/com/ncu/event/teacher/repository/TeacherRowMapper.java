package com.ncu.event.teacher.repository;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.ncu.event.teacher.model.Organizer;


public class TeacherRowMapper implements RowMapper<Organizer>{

    @Override
    public Organizer mapRow(ResultSet rs,int rownum) throws SQLException{
        if(rs == null){
            return null;
        }

        String teacherId = rs.getString("t_id");
        String teacherName = rs.getString("t_name");
        return new Organizer(teacherId,teacherName);
    }
}
