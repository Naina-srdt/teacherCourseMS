package com.teacherCourse.record;

public record CourseRecord (

        Long course_id,
        String course_name,
        String course_code,
        Long teacher_id
) {}