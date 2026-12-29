package com.example.LearningManagementSystem.dto;

import java.util.List;

public record CourseResponse(

        Long id,
        String name,
        String description,
        Long teacherId,
        List<Long> groupIds
) {}
