package com.example.lms.lessons;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface LessonRepository extends JpaRepository<LessonEntity, UUID> {
    
    List<LessonEntity> findByCourseIdOrderBySortOrder(UUID courseId);
    
    @Query("SELECT COUNT(l) FROM LessonEntity l WHERE l.course.id = :courseId")
    long countByCourseId(@Param("courseId") UUID courseId);
}


