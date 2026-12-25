package com.example.LearningManagementSystem.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = ScheduleTimeValidator.class)
public @interface ValidScheduleTime {

    String message() default "Время окончания занятия не должно быть позже времени начала";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
