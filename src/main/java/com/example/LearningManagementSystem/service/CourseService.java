package com.example.LearningManagementSystem.service;

import com.example.LearningManagementSystem.dto.CourseRequest;
import com.example.LearningManagementSystem.dto.CourseResponse;
import com.example.LearningManagementSystem.entity.Course;
import com.example.LearningManagementSystem.entity.Group;
import com.example.LearningManagementSystem.entity.Teacher;
import com.example.LearningManagementSystem.exception.BusinessException;
import com.example.LearningManagementSystem.exception.ResourceNotFoundException;
import com.example.LearningManagementSystem.mapper.CourseMapper;
import com.example.LearningManagementSystem.repository.CourseRepository;
import com.example.LearningManagementSystem.repository.GroupRepository;
import com.example.LearningManagementSystem.repository.ScheduleRepository;
import com.example.LearningManagementSystem.repository.TeacherRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class CourseService  extends BaseService<Course, Long, CourseRequest, CourseResponse> {

    private final CourseRepository courseRepository;
    private final CourseMapper courseMapper;
    private final TeacherRepository teacherRepository;
    private final GroupRepository groupRepository;
    private final ScheduleRepository scheduleRepository;

    public CourseService(CourseRepository courseRepository, CourseMapper courseMapper, TeacherRepository teacherRepository, GroupRepository groupRepository, ScheduleRepository scheduleRepository) {
        super(courseRepository);
        this.courseRepository = courseRepository;
        this.courseMapper = courseMapper;
        this.teacherRepository = teacherRepository;
        this.groupRepository = groupRepository;
        this.scheduleRepository = scheduleRepository;
    }

    @Transactional(readOnly = true)
    public Page<CourseResponse> getAll(Pageable pageable) {
        return super.getAll(pageable, courseMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public CourseResponse getById(Long id) {
        return super.getById(id, courseMapper::toResponse, "Курс с ID " + id + " не найден");
    }

    @Transactional
    public void deleteById(Long id) {

        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Курс с ID " + id + " не найден"));

        if (scheduleRepository.existsByCourse_Id(id)) {
            throw new BusinessException("Нельзя удалить курс: он используется в расписании");
        }

        courseRepository.delete(course);
    }

    @Transactional
    public CourseResponse create(CourseRequest request) {

        Teacher teacher = teacherRepository.findById(request.teacherId())
                .orElseThrow(() -> new ResourceNotFoundException("Преподаватель с ID " + request.teacherId() + " не найден"));

        List<Long> groupIds = request.groupIds() == null
                ? List.of()
                : request.groupIds();

        List<Group> groups = groupRepository.findAllById(groupIds);

        if (groups.size() != groupIds.size()) {
            throw new ResourceNotFoundException("Не все группы найдены");
        }

        Course course = courseMapper.toEntity(request);

        course.setTeacher(teacher);
        groups.forEach(course::addGroup);

        Course savedCourse = courseRepository.save(course);

        return courseMapper.toResponse(savedCourse);
    }

    @Transactional
    public CourseResponse update(Long id, CourseRequest request) {

        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Курс с ID " + id + " не найден"));

        Teacher teacher = teacherRepository.findById(request.teacherId())
                .orElseThrow(() -> new ResourceNotFoundException("Преподаватель с ID " + request.teacherId() + " не найден"));

        if (scheduleRepository.existsByCourse_IdAndTeacher_IdNot(
                id, teacher.getId())) {
            throw new BusinessException("Нельзя изменить преподавателя: курс используется в расписании");
        }

        if (request.groupIds() != null) {

            List<Long> groupIds = request.groupIds();

            List<Group> groups = groupRepository.findAllById(groupIds);

            if (groups.size() != groupIds.size()) {
                throw new ResourceNotFoundException("Не все группы найдены");
            }

            boolean hasInvalidSchedule;

            if (groupIds.isEmpty()) {
                hasInvalidSchedule = scheduleRepository.existsByCourse_Id(id);
            } else {
                hasInvalidSchedule = scheduleRepository
                        .existsByCourse_IdAndGroup_IdNotIn(id, groupIds);
            }

            if (hasInvalidSchedule) {
                throw new BusinessException("Нельзя изменить список групп: курс используется в расписании");
            }

            new ArrayList<>(course.getGroups())
                    .forEach(course::removeGroup);

            groups.forEach(course::addGroup);
        }

        courseMapper.updateEntity(request, course);

        course.setTeacher(teacher);

        Course savedCourse = courseRepository.save(course);

        return courseMapper.toResponse(savedCourse);
    }
}
