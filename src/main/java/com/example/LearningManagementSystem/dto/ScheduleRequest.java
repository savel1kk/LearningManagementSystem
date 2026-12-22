package com.example.LearningManagementSystem.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDateTime;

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
