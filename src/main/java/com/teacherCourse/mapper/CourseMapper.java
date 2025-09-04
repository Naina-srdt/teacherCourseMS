package com.teacherCourse.mapper;

import com.teacherCourse.entity.Course;
import com.teacherCourse.entity.Teacher;
import com.teacherCourse.record.CourseRecord;
import org.springframework.stereotype.Component;

@Component
public class CourseMapper {

    public CourseRecord toRecord(Course course){
           return new CourseRecord(
                   course.getCourse_id(),
                   course.getCourse_name(),
                   course.getCourse_code(),
                   course.getTeacher().getTeacher_id()
           );
    }

    public Course toEntity(CourseRecord courseRecord, Teacher teacher){
        Course course = new Course();
        course.setCourse_id(courseRecord.course_id());
        course.setCourse_name(courseRecord.course_name());
        course.setCourse_code(courseRecord.course_code());
        course.setTeacher(teacher);
        return course;
    }
}
