package com.example.LearningManagementSystem.mapper;

import com.example.LearningManagementSystem.dto.ScheduleRequest;
import com.example.LearningManagementSystem.dto.ScheduleResponse;
import com.example.LearningManagementSystem.entity.Course;
import com.example.LearningManagementSystem.entity.Group;
import com.example.LearningManagementSystem.entity.Schedule;
import com.example.LearningManagementSystem.entity.Teacher;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ScheduleMapper {


    @Mapping(target = "id", ignore = true)
    @Mapping(target = "course", ignore = true)
    @Mapping(target = "group", ignore = true)
    @Mapping(target = "teacher", ignore = true)
    Schedule toEntity(ScheduleRequest request);

    @Mapping(target = "groupId", source = "group")
    @Mapping(target = "teacherId", source = "teacher")
    @Mapping(target = "courseId", source = "course")
    ScheduleResponse toResponse(Schedule schedule);

    default Long map(Teacher teacher) {
        return teacher == null ? null : teacher.getId();
    }

    default Long map(Group group) {
        return group == null ? null : group.getId();
    }

    default Long map(Course course) {
        return course == null ? null : course.getId();
    }

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "group", ignore = true)
    @Mapping(target = "teacher", ignore = true)
    @Mapping(target = "course", ignore = true)
    void updateEntity(ScheduleRequest request, @MappingTarget Schedule schedule);
}
