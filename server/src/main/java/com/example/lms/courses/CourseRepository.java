package com.example.lms.courses;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface CourseRepository extends JpaRepository<CourseEntity, UUID> {
    
    Optional<CourseEntity> findBySlug(String slug);
    
    boolean existsBySlug(String slug);
    
    List<CourseEntity> findByInstructorId(UUID instructorId);
    
    @Query(value = "SELECT * FROM courses c " +
           "WHERE (:search = '' OR LOWER(c.title) LIKE LOWER(CONCAT('%', :search, '%')) " +
           "   OR LOWER(c.description) LIKE LOWER(CONCAT('%', :search, '%'))) " +
           "AND (:category = '' OR c.category = :category) " +
           "AND (CAST(:instructorId AS uuid) IS NULL OR c.instructor_id = CAST(:instructorId AS uuid)) " +
           "AND (:publishedOnly = false OR c.is_published = true)",
           nativeQuery = true)
    Page<CourseEntity> searchCourses(
        @Param("search") String search,
        @Param("category") String category,
        @Param("instructorId") UUID instructorId,
        @Param("publishedOnly") boolean publishedOnly,
        Pageable pageable
    );
    
    @Query("SELECT COUNT(e) FROM EnrollmentEntity e WHERE e.course.id = :courseId")
    long countEnrollments(@Param("courseId") UUID courseId);
}


