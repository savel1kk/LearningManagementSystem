package com.example.LearningManagementSystem.dto;

import jakarta.validation.constraints.*;

import java.util.List;

public record StudentRequest(

    @NotBlank
    @Size(max = 100)
    String firstName,

    @NotBlank
    @Size(max = 100)
    String lastName,

    @NotEmpty(message = "Студент должен состоять минимум в одной группе")
    List<@NotNull @Positive Long> groupIds
){}
