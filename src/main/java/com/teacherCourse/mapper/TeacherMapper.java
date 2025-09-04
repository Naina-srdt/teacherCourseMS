package com.teacherCourse.mapper;

import com.teacherCourse.entity.Teacher;
import com.teacherCourse.record.TeacherRecord;
import org.springframework.stereotype.Component;

@Component
public class TeacherMapper {

    public Teacher toEntity(TeacherRecord teacherRecord){
        Teacher teacher = new Teacher();
        teacher.setTeacher_id(teacherRecord.teacher_id());
        teacher.setTeacher_name(teacherRecord.teacher_name());
        teacher.setTeacher_email(teacherRecord.teacher_email());
        return teacher;
    }

    public TeacherRecord toRecord(Teacher teacher){
        return new TeacherRecord(
                teacher.getTeacher_id(),
                teacher.getTeacher_name(),
                teacher.getTeacher_email()
        );
    }
}
