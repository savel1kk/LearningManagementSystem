package com.example.LearningManagementSystem.validation;

import com.example.LearningManagementSystem.dto.ScheduleRequest;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class ScheduleTimeValidator implements ConstraintValidator<ValidScheduleTime, ScheduleRequest> {

    @Override
    public boolean isValid(ScheduleRequest request, ConstraintValidatorContext context) {

        if (request == null || request.startAt() == null || request.endAt() == null) {
            return true;
        }

        return request.startAt().isBefore(request.endAt());
    }
}
