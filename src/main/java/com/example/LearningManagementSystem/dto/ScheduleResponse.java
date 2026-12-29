package com.example.LearningManagementSystem.dto;

import java.time.LocalDateTime;

public record ScheduleResponse(

        Long id,
        Long groupId,
        Long teacherId,
        Long courseId,
        LocalDateTime startAt,
        LocalDateTime endAt
) {}
