package com.ncu.event.attendee.repository;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;
import com.ncu.event.attendee.model.Attendee;
import org.springframework.lang.Nullable;
public class AttendeeRowMapper implements RowMapper<Attendee> {

    @Override
    @Nullable
    public Attendee mapRow(@Nullable ResultSet rs, int rownum) throws SQLException {
        if (rs == null) {
            return null;
        }

        Attendee attendee = new Attendee();
        attendee.setStudentId(rs.getString("s_id"));
        attendee.setStudentName(rs.getString("s_name"));
        return attendee;
    }
}
