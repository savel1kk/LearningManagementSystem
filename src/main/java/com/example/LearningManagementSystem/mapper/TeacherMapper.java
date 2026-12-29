package com.example.LearningManagementSystem.mapper;

import com.example.LearningManagementSystem.dto.TeacherRequest;
import com.example.LearningManagementSystem.dto.TeacherResponse;
import com.example.LearningManagementSystem.entity.Teacher;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface TeacherMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "courses", ignore = true)
    Teacher toEntity(TeacherRequest request);

    TeacherResponse toResponse(Teacher teacher);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "courses", ignore = true)
    void updateEntity(TeacherRequest request, @MappingTarget Teacher teacher);
}
