package com.example.LearningManagementSystem.mapper;

import com.example.LearningManagementSystem.dto.StudentRequest;
import com.example.LearningManagementSystem.dto.StudentResponse;
import com.example.LearningManagementSystem.entity.Group;
import com.example.LearningManagementSystem.entity.Student;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface StudentMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "groups", ignore = true)
    Student toEntity(StudentRequest request);

    @Mapping(target = "groupIds", source = "groups")
    StudentResponse toResponse(Student student);

    default Long map(Group group) {
        return group == null ? null : group.getId();
    }

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "groups", ignore = true)
    void updateEntity(StudentRequest request, @MappingTarget Student student);
}
