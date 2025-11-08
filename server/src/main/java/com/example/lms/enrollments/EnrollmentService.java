package com.example.lms.enrollments;

import com.example.lms.common.ConflictException;
import com.example.lms.common.CurrentUser;
import com.example.lms.common.ResourceNotFoundException;
import com.example.lms.courses.CourseEntity;
import com.example.lms.courses.CourseRepository;
import com.example.lms.enrollments.dto.EnrollmentSummary;
import com.example.lms.users.UserEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final CourseRepository courseRepository;
    private final CurrentUser currentUser;

    @Transactional
    public EnrollmentSummary enrollInCourse(UUID courseId) {
        UserEntity user = currentUser.get();

        CourseEntity course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));

        // Verify course is published
        if (!course.getIsPublished()) {
            throw new IllegalArgumentException("Cannot enroll in unpublished course");
        }

        // Check if already enrolled
        if (enrollmentRepository.existsByUserIdAndCourseId(user.getId(), courseId)) {
            throw new ConflictException("Already enrolled in this course");
        }

        EnrollmentEntity enrollment = EnrollmentEntity.builder()
                .user(user)
                .course(course)
                .build();

        enrollment = enrollmentRepository.save(enrollment);

        return toEnrollmentSummary(enrollment);
    }

    @Transactional(readOnly = true)
    public List<EnrollmentSummary> getUserEnrollments() {
        UUID userId = currentUser.getId();
        return enrollmentRepository.findByUserId(userId).stream()
                .map(this::toEnrollmentSummary)
                .toList();
    }

    private EnrollmentSummary toEnrollmentSummary(EnrollmentEntity enrollment) {
        return EnrollmentSummary.builder()
                .id(enrollment.getId())
                .courseId(enrollment.getCourse().getId())
                .courseTitle(enrollment.getCourse().getTitle())
                .courseSlug(enrollment.getCourse().getSlug())
                .courseThumbnailUrl(enrollment.getCourse().getThumbnailUrl())
                .enrolledAt(enrollment.getEnrolledAt())
                .build();
    }
}


