package com.example.LearningManagementSystem.dto;

import jakarta.validation.constraints.*;

import java.util.List;

public record CourseRequest(

        @NotBlank
        @Size(max = 2000)
        String name,

        @Size(max = 2000)
        String description,

        @NotNull
        @Positive
        Long teacherId,


        List<@NotNull @Positive Long>  groupIds

) {}
