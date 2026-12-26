package com.example.LearningManagementSystem.validation;

import com.example.LearningManagementSystem.entity.Group;
import com.example.LearningManagementSystem.entity.Student;
import com.example.LearningManagementSystem.exception.BusinessException;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class GroupValidator {

    public void validateStudentGroups(Group group, List<Student> newStudents) {
        Set<Long> newStudentsIds = newStudents.stream()
                .map(Student::getId)
                .collect(Collectors.toSet());

        for (Student oldStudent : group.getStudents()) {
            if (!newStudentsIds.contains(oldStudent.getId())
                    && oldStudent.getGroups().size() == 1) {
                throw new BusinessException("Нельзя удалить студента из последней группы");
            }
        }
    }

    public void validateGroupDeletion(Group group) {
        boolean hasStudentWithoutOtherGroups = group.getStudents().stream()
                .anyMatch(student -> student.getGroups().size() == 1);

        if (hasStudentWithoutOtherGroups) {
            throw new BusinessException("Нельзя удалить группу: некоторые студенты состоят только в ней");
        }
    }
}
