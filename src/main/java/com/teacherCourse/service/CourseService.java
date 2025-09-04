package com.teacherCourse.service;

import com.teacherCourse.entity.Course;
import com.teacherCourse.entity.Teacher;
import com.teacherCourse.exception.CustomException;
import com.teacherCourse.mapper.CourseMapper;
import com.teacherCourse.record.CourseRecord;
import com.teacherCourse.repository.CourseRepo;
import com.teacherCourse.repository.TeacherRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CourseService {

    private final CourseRepo courseRepo;
    private final CourseMapper courseMapper;
    private final TeacherRepo teacherRepo;

    public CourseService(CourseRepo courseRepo, CourseMapper courseMapper, TeacherRepo teacherRepo) {
        this.courseRepo = courseRepo;
        this.courseMapper = courseMapper;
        this.teacherRepo = teacherRepo;
    }

//    public CourseRecord createCourse(CourseRecord record) {
//        Teacher teacher = teacherRepo.findById(record.teacher_id())
//                .orElseThrow(() -> new CustomException("Teacher not found" + record.teacher_id()));
//
//        Course course = courseMapper.toEntity(record, teacher);
//        return courseMapper.toRecord(courseRepo.save(course));
//    }

    public Course assignCourseToTeacher(Long courseId, Long teacherId) {
        Teacher teacher = teacherRepo.findById(teacherId)
                .orElseThrow(() ->new CustomException("Teacher not found" + teacherId));
        Course course = courseRepo.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found" + courseId));
        course.setTeacher(teacher);
        return courseRepo.save(course);
    }

    //
    public CourseRecord reassignTeacher(Long courseId, Long newTeacherId) {
        Course course = courseRepo.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        Teacher newTeacher = teacherRepo.findById(newTeacherId)
                .orElseThrow(() -> new RuntimeException("Teacher not found"));

        course.setTeacher(newTeacher);
        Course updated = courseRepo.save(course);

        return courseMapper.toRecord(updated);
    }

    //
    public List<CourseRecord> getTeacherByCourses(Long teacherId) {
        return courseRepo.findByTeacherId(teacherId).stream()
                .map(courseMapper::toRecord).collect(Collectors.toList());
    }
}
