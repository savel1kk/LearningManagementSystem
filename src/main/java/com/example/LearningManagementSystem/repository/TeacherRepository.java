package com.example.LearningManagementSystem.repository;

import com.example.LearningManagementSystem.entity.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface TeacherRepository extends JpaRepository<Teacher, Long> {

    @Query(""" 
SELECT CASE WHEN COUNT(c) > 0 THEN true ELSE false END 
FROM Course c
WHERE c.teacher.id = :teacherId
""")
    boolean existsByTeacherId(@Param("teacherId") Long teacherId);
}
