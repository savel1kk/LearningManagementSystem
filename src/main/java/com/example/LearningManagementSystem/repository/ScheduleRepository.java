package com.example.LearningManagementSystem.repository;

import com.example.LearningManagementSystem.entity.Schedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ScheduleRepository extends JpaRepository<Schedule, Long> {

    @Transactional
    long deleteByEndAtBefore(LocalDateTime dateTime);

    List<Schedule> findAllByGroupId(Long groupId);

    List<Schedule> findAllByTeacherId(Long teacherId);

    boolean existsByCourse_Id(Long courseId);

    boolean existsByTeacher_Id(Long teacherId);
}
