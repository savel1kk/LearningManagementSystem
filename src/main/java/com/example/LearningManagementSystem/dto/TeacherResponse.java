package com.example.LearningManagementSystem.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

import java.util.List;

public record TeacherResponse(

        Long id,
        String firstName,
        String lastName
) {}
