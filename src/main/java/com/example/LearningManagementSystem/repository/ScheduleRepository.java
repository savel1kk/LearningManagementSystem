package com.example.LearningManagementSystem.repository;

import com.example.LearningManagementSystem.entity.Schedule;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ScheduleRepository extends JpaRepository<Schedule, Long> {

    @Transactional
    long deleteByEndAtBefore(LocalDateTime dateTime);

    Page<Schedule> findAllByGroup_Id(Long groupId, Pageable pageable);

    Page<Schedule> findAllByTeacher_Id(Long teacherId, Pageable pageable);

    boolean existsByCourse_Id(Long courseId);

    boolean existsByTeacher_Id(Long teacherId);

    boolean existsByGroup_Id(Long groupId);

    boolean existsByCourse_IdAndTeacher_IdNot(Long courseId, Long teacherId);

    boolean existsByCourse_IdAndGroup_IdNotIn(Long courseId, List<Long> groupIds);

}
