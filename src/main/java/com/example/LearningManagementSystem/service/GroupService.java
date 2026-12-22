package com.example.LearningManagementSystem.service;

import com.example.LearningManagementSystem.dto.GroupRequest;
import com.example.LearningManagementSystem.dto.GroupResponse;
import com.example.LearningManagementSystem.entity.Group;
import com.example.LearningManagementSystem.entity.Student;
import com.example.LearningManagementSystem.exception.ResourceNotFoundException;
import com.example.LearningManagementSystem.mapper.GroupMapper;
import com.example.LearningManagementSystem.repository.GroupRepository;
import com.example.LearningManagementSystem.repository.StudentRepository;
import com.example.LearningManagementSystem.validation.GroupValidator;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;


@Service
public class GroupService extends BaseService<Group, Long, GroupRequest, GroupResponse> {

    private final GroupRepository groupRepository;
    private final GroupMapper groupMapper;
    private final StudentRepository studentRepository;
    private final GroupValidator groupValidator;

    public GroupService(GroupRepository groupRepository, GroupMapper groupMapper, StudentRepository studentRepository, GroupValidator groupValidator) {
        super(groupRepository);
        this.groupRepository = groupRepository;
        this.groupMapper = groupMapper;
        this.studentRepository = studentRepository;
        this.groupValidator = groupValidator;
    }

    @Transactional(readOnly = true)
    public Page<GroupResponse> getAll(Pageable pageable) {
        return super.getAll(pageable, groupMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public GroupResponse getById(Long id) {
        return super.getById(id, groupMapper::toResponse, "Данной группы " + id + " не существует");
    }


    @Transactional
    public void deleteById(Long id) {
        Group group = groupRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Группа с ID " + id + " не найдена"));

        groupValidator.validateGroupDeletion(group);

        groupRepository.delete(group);
    }

    @Transactional
    public GroupResponse create(GroupRequest request){
        List<Student> students = studentRepository.findAllById(request.studentIds());

        if (students.size() != request.studentIds().size()) {
            throw new IllegalArgumentException("Не все студенты были найдены");
        }

        Group group = groupMapper.toEntity(request);

        students.forEach(group::addStudent);

        Group savedGroup = groupRepository.save(group);

        return groupMapper.toResponse(savedGroup);
    }

    @Transactional
    public GroupResponse update(Long id, GroupRequest request) {
        Group group = groupRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Данной группы " + id + " не существует"));

        List<Student> students = studentRepository.findAllById(request.studentIds());

        if (students.size() != request.studentIds().size()) {
            throw new IllegalArgumentException("Не все студенты были найдены");
        }

        groupValidator.validateStudentGroups(group, students);

        groupMapper.updateEntity(request, group);

        new ArrayList<>(group.getStudents())
                .forEach(group::removeStudent);

        students.forEach(group::addStudent);

        Group savedGroup = groupRepository.save(group);

        return groupMapper.toResponse(savedGroup);
    }

}
