package com.ncu.event.attendee.irepository;

import java.util.List;
import com.ncu.event.attendee.model.Attendee;

public interface IAttendeeRepository {

    public List<Attendee> getAllStudent();
    Attendee getStudentById(String studentId);
    Attendee addStudent(Attendee attendee);
       Integer getStudentCount();

}
