package com.example.LearningManagementSystem.service;

import com.example.LearningManagementSystem.dto.ScheduleRequest;
import com.example.LearningManagementSystem.dto.ScheduleResponse;
import com.example.LearningManagementSystem.entity.Course;
import com.example.LearningManagementSystem.entity.Group;
import com.example.LearningManagementSystem.entity.Schedule;
import com.example.LearningManagementSystem.entity.Teacher;
import com.example.LearningManagementSystem.exception.ResourceNotFoundException;
import com.example.LearningManagementSystem.mapper.ScheduleMapper;
import com.example.LearningManagementSystem.repository.CourseRepository;
import com.example.LearningManagementSystem.repository.GroupRepository;
import com.example.LearningManagementSystem.repository.ScheduleRepository;
import com.example.LearningManagementSystem.repository.TeacherRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ScheduleService extends BaseService<Schedule, Long, ScheduleRequest, ScheduleResponse> {


    private final ScheduleRepository scheduleRepository;
    private final ScheduleMapper scheduleMapper;
    private final GroupRepository groupRepository;
    private final TeacherRepository teacherRepository;
    private final CourseRepository courseRepository;

    public ScheduleService(ScheduleRepository scheduleRepository, ScheduleMapper scheduleMapper, GroupRepository groupRepository, TeacherRepository teacherRepository, CourseRepository courseRepository) {
        super(scheduleRepository);
        this.scheduleRepository = scheduleRepository;
        this.scheduleMapper = scheduleMapper;
        this.groupRepository = groupRepository;
        this.teacherRepository = teacherRepository;
        this.courseRepository = courseRepository;
    }

    @Transactional(readOnly = true)
    public Page<ScheduleResponse> getAll(Pageable pageable) {
        return super.getAll(pageable, scheduleMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public ScheduleResponse getById(Long id) {
        return super.getById(
                id,
                scheduleMapper::toResponse,
                "Запись расписания с ID " + id + " не найдена"
        );
    }

    @Transactional
    public void deleteById(Long id) {
        super.deleteById(id, "Запись расписания с ID " + id + " не найдена");
    }

    @Transactional
    public ScheduleResponse create(ScheduleRequest request) {
        Group group = groupRepository.findById(request.groupId())
                .orElseThrow(() -> new IllegalArgumentException("Группа с ID " + request.groupId() + " не найдена"));

        Teacher teacher = teacherRepository.findById(request.teacherId())
                .orElseThrow(() -> new IllegalArgumentException("Преподаватель с ID " + request.teacherId() + " не найден"));

        Course course = courseRepository.findById(request.courseId())
                .orElseThrow(() -> new IllegalArgumentException("Курс с ID " + request.courseId() + " не найден"));

        Schedule schedule = scheduleMapper.toEntity(request);

        schedule.setGroup(group);
        schedule.setTeacher(teacher);
        schedule.setCourse(course);

        Schedule savedSchedule = scheduleRepository.save(schedule);

        return scheduleMapper.toResponse(savedSchedule);
    }

    @Transactional
    public ScheduleResponse update (Long id, ScheduleRequest request) {
        Schedule schedule = scheduleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Запись расписания с ID " + id + " не найдена"));

        Group group = groupRepository.findById(request.groupId())
                .orElseThrow(() -> new IllegalArgumentException("Группа с ID " + request.groupId() + " не найдена"));

        Teacher teacher = teacherRepository.findById(request.teacherId())
                .orElseThrow(() -> new IllegalArgumentException("Преподаватель с ID " + request.teacherId() + " не найден"));

        Course course = courseRepository.findById(request.courseId())
                .orElseThrow(() -> new IllegalArgumentException("Курс с ID " + request.courseId() + " не найден"));

        scheduleMapper.updateEntity(request, schedule);

        schedule.setGroup(group);
        schedule.setTeacher(teacher);
        schedule.setCourse(course);

        Schedule updatedSchedule = scheduleRepository.save(schedule);

        return scheduleMapper.toResponse(updatedSchedule);
    }

    @Transactional(readOnly = true)
    public List<ScheduleResponse> getAllByGroupId(Long groupId) {
        return scheduleRepository.findAllByGroupId(groupId)
                .stream()
                .map(scheduleMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ScheduleResponse> getAllByTeacherId(Long teacherId) {
        return scheduleRepository.findAllByTeacherId(teacherId)
                .stream()
                .map(scheduleMapper::toResponse)
                .toList();
    }
}

