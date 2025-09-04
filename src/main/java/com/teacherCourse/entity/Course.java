package com.teacherCourse.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long course_id;
    private String course_name;
    private String course_code;

    @ManyToOne
    @JoinColumn(name = "teacher_id")
    private Teacher teacher;
}
