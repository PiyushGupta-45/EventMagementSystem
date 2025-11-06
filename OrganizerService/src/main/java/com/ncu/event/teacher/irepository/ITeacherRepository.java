package com.ncu.event.teacher.irepository;
import java.util.List;

import com.ncu.event.teacher.model.Organizer;

public interface ITeacherRepository {

    public List<Organizer> getAllTeacher();
    Organizer getTeacherById(String teacherId);
    Organizer addTeacher(Organizer organizer);

}
