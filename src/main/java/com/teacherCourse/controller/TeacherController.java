package com.teacherCourse.controller;

import com.teacherCourse.record.CourseRecord;
import com.teacherCourse.record.TeacherRecord;
import com.teacherCourse.service.CourseService;
import com.teacherCourse.service.TeacherService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/teachers")
public class TeacherController {

    private final TeacherService teacherService;
    private final CourseService courseService;

    public TeacherController(TeacherService teacherService, CourseService courseService) {
        this.teacherService = teacherService;
        this.courseService = courseService;
    }

    @PostMapping("/add")
    public TeacherRecord create(@RequestBody TeacherRecord teacherRecord){
        return teacherService.addTeacher(teacherRecord);
    }

    @GetMapping("/{teacherId}/courses")
    public List<CourseRecord> getTeacherByCourses(@PathVariable Long teacherId){
        return courseService.getTeacherByCourses(teacherId);
    }
}
