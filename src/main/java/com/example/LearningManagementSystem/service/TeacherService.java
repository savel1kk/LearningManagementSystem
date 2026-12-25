package com.example.LearningManagementSystem.service;

import com.example.LearningManagementSystem.dto.TeacherRequest;
import com.example.LearningManagementSystem.dto.TeacherResponse;
import com.example.LearningManagementSystem.entity.Teacher;
import com.example.LearningManagementSystem.exception.BusinessException;
import com.example.LearningManagementSystem.exception.ResourceNotFoundException;
import com.example.LearningManagementSystem.mapper.TeacherMapper;
import com.example.LearningManagementSystem.repository.CourseRepository;
import com.example.LearningManagementSystem.repository.ScheduleRepository;
import com.example.LearningManagementSystem.repository.TeacherRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
public class TeacherService  extends BaseService<Teacher, Long,TeacherRequest, TeacherResponse> {

    private final TeacherRepository teacherRepository;
    private final TeacherMapper teacherMapper;
    private final ScheduleRepository scheduleRepository;

    public TeacherService(TeacherRepository teacherRepository, TeacherMapper teacherMapper, ScheduleRepository scheduleRepository) {
        super(teacherRepository);
        this.teacherRepository = teacherRepository;
        this.teacherMapper = teacherMapper;
        this.scheduleRepository = scheduleRepository;
    }

    @Transactional(readOnly = true)
    public Page<TeacherResponse> getAll(Pageable pageable) {
        return super.getAll(pageable, teacherMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public TeacherResponse getById(Long id) {
        return super.getById(id, teacherMapper::toResponse, "Преподаватель с ID " + id + " не найден");
    }

    @Transactional
    public void deleteById(Long id) {

        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Преподаватель с ID " + id + " не найден"));

        if (teacherRepository.existsByTeacherId(id)) {
            throw new BusinessException("Нельзя удалить преподавателя: за ним закреплены курсы");
        }

        if (scheduleRepository.existsByTeacher_Id(id)) {
            throw new BusinessException("Нельзя удалить преподавателя: он используется в расписании");
        }

        teacherRepository.delete(teacher);
    }

    @Transactional
    public TeacherResponse create(TeacherRequest request) {
        Teacher teacher = teacherMapper.toEntity(request);

        Teacher savedTeacher = teacherRepository.save(teacher);

        return teacherMapper.toResponse(savedTeacher);
    }

    @Transactional
    public TeacherResponse update(Long id, TeacherRequest request) {
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Преподаватель с ID " + id + " не найден"));

        teacherMapper.updateEntity(request, teacher);

        Teacher savedTeacher = teacherRepository.save(teacher);

        return teacherMapper.toResponse(savedTeacher);
    }
}
