package com.example.LearningManagementSystem.mapper;

import com.example.LearningManagementSystem.dto.GroupRequest;
import com.example.LearningManagementSystem.dto.GroupResponse;
import com.example.LearningManagementSystem.entity.Group;
import com.example.LearningManagementSystem.entity.Student;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface GroupMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "students", ignore = true)
    @Mapping(target = "courses", ignore = true)
    Group toEntity(GroupRequest request);

    @Mapping(target = "studentIds", source = "students")
    GroupResponse toResponse(Group group);

    default Long map(Student student) {
        return student == null ? null : student.getId();
    }

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "students", ignore = true)
    @Mapping(target = "courses", ignore = true)
    void updateEntity(GroupRequest request, @MappingTarget Group group);
}
