package com.example.LearningManagementSystem.dto;

import com.example.LearningManagementSystem.validation.ValidScheduleTime;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDateTime;

@ValidScheduleTime
public record ScheduleRequest(

        @NotNull
        @Positive
        Long groupId,

        @NotNull
        @Positive
        Long teacherId,

        @NotNull
        @Positive
        Long courseId,

        @NotNull
        LocalDateTime startAt,

        @NotNull
        LocalDateTime endAt
) {}
