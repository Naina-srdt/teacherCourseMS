package com.teacherCourse.service;

import com.teacherCourse.entity.Teacher;
import com.teacherCourse.mapper.TeacherMapper;
import com.teacherCourse.record.TeacherRecord;
import com.teacherCourse.repository.TeacherRepo;
import org.springframework.stereotype.Service;

@Service
public class TeacherService {

    private final TeacherRepo teacherRepo;
    private final TeacherMapper teacherMapper;



    public TeacherService(TeacherRepo teacherRepo, TeacherMapper teacherMapper) {
        this.teacherRepo = teacherRepo;
        this.teacherMapper = teacherMapper;
    }

    public TeacherRecord addTeacher(TeacherRecord teacherRecord) {
        Teacher teacher = teacherMapper.toEntity(teacherRecord);
        return teacherMapper.toRecord(teacherRepo.save(teacher));
    }



    //Get all tasks of an intern
//    public List<TaskDto> getTaskByIntern(Long internId) {
//        return taskRepo.findByInternId(internId).stream()
//                .map(taskMapper::toDto)
//                .collect(Collectors.toList());
//    }
}
