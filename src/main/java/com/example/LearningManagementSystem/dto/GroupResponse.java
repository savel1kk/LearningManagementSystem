package com.example.LearningManagementSystem.dto;

import java.util.List;

public record GroupResponse(

        Long id,
        String name,
        List<Long> studentIds
) {}
