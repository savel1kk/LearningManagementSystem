package com.example.LearningManagementSystem.service;


import com.example.LearningManagementSystem.dto.StudentRequest;
import com.example.LearningManagementSystem.dto.StudentResponse;
import com.example.LearningManagementSystem.entity.Group;
import com.example.LearningManagementSystem.entity.Student;
import com.example.LearningManagementSystem.exception.ResourceNotFoundException;
import com.example.LearningManagementSystem.mapper.StudentMapper;
import com.example.LearningManagementSystem.repository.GroupRepository;
import com.example.LearningManagementSystem.repository.StudentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;



@Service
public class StudentService extends BaseService<Student, Long, StudentRequest, StudentResponse> {

    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;
    private final GroupRepository groupRepository;

    public StudentService(StudentRepository studentRepository, StudentMapper studentMapper, GroupRepository groupRepository) {
        super(studentRepository);

        this.studentRepository = studentRepository;
        this.studentMapper = studentMapper;
        this.groupRepository = groupRepository;
    }

    @Transactional(readOnly = true)
    public Page<StudentResponse> getAll(Pageable pageable) {
        return super.getAll(pageable, studentMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public StudentResponse getById(Long id){
        return super.getById(id, studentMapper::toResponse, "Студента с  ID " + id +  " не найден");
    }

    @Transactional
    public void deleteById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Студент с ID " + id + " не найден"));

        new ArrayList<>(student.getGroups())
                .forEach(student::removeGroup);

        studentRepository.delete(student);
    }

    @Transactional
    public StudentResponse create(StudentRequest request) {
        List<Group> groups = groupRepository.findAllById(request.groupIds());

        if (groups.size() != request.groupIds().size()) {
            throw new IllegalArgumentException("Не все группы были найдены");
        }

        Student student = studentMapper.toEntity(request);

        groups.forEach(student::addGroup);

        Student savedStudent = studentRepository.save(student);

        return studentMapper.toResponse(savedStudent);
    }

    @Transactional
    public StudentResponse update(Long id, StudentRequest request) {
       Student student = studentRepository.findById(id)
               .orElseThrow(() -> new ResourceNotFoundException("Студента с  ID " + id + " не найден"));

       List<Group> groups = groupRepository.findAllById(request.groupIds());

       if (groups.size() != request.groupIds().size()) {
           throw new IllegalArgumentException("Не все группы были найдены");
       }

       studentMapper.updateEntity(request, student);

       new ArrayList<>(student.getGroups())
               .forEach(student::removeGroup);

       groups.forEach(student::addGroup);

       Student savedStudent = studentRepository.save(student);

       return studentMapper.toResponse(savedStudent);
    }

}
