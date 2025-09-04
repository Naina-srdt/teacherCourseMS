package com.teacherCourse.controller;

import com.teacherCourse.entity.Course;
import com.teacherCourse.record.CourseRecord;
import com.teacherCourse.service.CourseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @PostMapping("/{courseId}/assign-teacher/{teacherId}")
    public ResponseEntity<Course> assignCourseToTeacher(@PathVariable Long courseId,
                                                        @PathVariable Long teacherId){
        Course record = courseService.assignCourseToTeacher(courseId, teacherId);
        return new ResponseEntity<>(record , HttpStatus.CREATED);
    }

    @PutMapping("/{courseId}/re-assign/{newTeacherId}")
    public ResponseEntity<CourseRecord> reassignTeacher(
            @PathVariable Long courseId,
            @PathVariable Long newTeacherId) {

        CourseRecord updated = courseService.reassignTeacher(courseId, newTeacherId);
        return ResponseEntity.ok(updated);
    }
}
