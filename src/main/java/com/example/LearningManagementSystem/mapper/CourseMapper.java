package com.example.LearningManagementSystem.mapper;

import com.example.LearningManagementSystem.dto.CourseRequest;
import com.example.LearningManagementSystem.dto.CourseResponse;
import com.example.LearningManagementSystem.entity.Course;
import com.example.LearningManagementSystem.entity.Group;
import com.example.LearningManagementSystem.entity.Teacher;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface CourseMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "teacher", ignore = true)
    @Mapping(target = "groups", ignore = true)
    Course toEntity(CourseRequest request);

    @Mapping(target = "teacherId", source = "teacher")
    @Mapping(target = "groupIds", source = "groups")
    CourseResponse toResponse(Course course);

    default Long map(Teacher teacher) {
        return teacher == null ? null : teacher.getId();
    }

    default Long map(Group group) {
        return group == null ? null : group.getId();
    }

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "teacher", ignore = true)
    @Mapping(target = "groups", ignore = true)
    void updateEntity(CourseRequest request, @MappingTarget Course course);
}
