package com.example.LearningManagementSystem.controller;

import com.example.LearningManagementSystem.dto.ScheduleRequest;
import com.example.LearningManagementSystem.dto.ScheduleResponse;
import com.example.LearningManagementSystem.service.ScheduleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/schedule")
@RequiredArgsConstructor
public class ScheduleController {

    private final ScheduleService scheduleService;

    @GetMapping
    public Page<ScheduleResponse> getAll(@ParameterObject @PageableDefault(sort = "startAt") Pageable pageable) {
        return scheduleService.getAll(pageable);
    }

    @GetMapping("/{id}")
    public ScheduleResponse getById(@PathVariable Long id) {
        return scheduleService.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ScheduleResponse create(@Valid @RequestBody ScheduleRequest request) {
        return scheduleService.create(request);
    }

    @PutMapping("/{id}")
    public ScheduleResponse update(@PathVariable Long id, @Valid @RequestBody ScheduleRequest request) {
        return scheduleService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {
        scheduleService.deleteById(id);
    }

    @GetMapping("/group/{groupId}")
    public Page<ScheduleResponse> getAllByGroupId(@PathVariable Long groupId, @ParameterObject @PageableDefault(sort = "startAt") Pageable pageable) {
        return scheduleService.getAllByGroupId(groupId, pageable);
    }

    @GetMapping("/teacher/{teacherId}")
    public Page<ScheduleResponse> getAllByTeacherId(@PathVariable Long teacherId, @ParameterObject @PageableDefault(sort = "startAt") Pageable pageable) {
        return scheduleService.getAllByTeacherId(teacherId, pageable);
    }
}
