package com.example.LearningManagementSystem.dto;

import jakarta.validation.constraints.*;

import java.util.List;

public record GroupRequest(

        @NotBlank
        @Size(max = 100)
        String name,

        List<@NotNull @Positive Long> studentIds
) {}
