package com.example.lms.progress;

import com.example.lms.common.CurrentUser;
import com.example.lms.common.ResourceNotFoundException;
import com.example.lms.enrollments.EnrollmentEntity;
import com.example.lms.enrollments.EnrollmentRepository;
import com.example.lms.lessons.LessonEntity;
import com.example.lms.lessons.LessonRepository;
import com.example.lms.progress.dto.ProgressSummary;
import com.example.lms.progress.dto.ProgressUpdate;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProgressService {

    private final LessonProgressRepository progressRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final LessonRepository lessonRepository;
    private final CurrentUser currentUser;

    @Transactional(readOnly = true)
    public List<ProgressSummary> getCourseProgress(UUID courseId) {
        UUID userId = currentUser.getId();

        EnrollmentEntity enrollment = enrollmentRepository.findByUserIdAndCourseId(userId, courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Not enrolled in this course"));

        List<LessonEntity> lessons = lessonRepository.findByCourseIdOrderBySortOrder(courseId);
        List<LessonProgressEntity> progressList = progressRepository.findByEnrollmentId(enrollment.getId());

        return lessons.stream().map(lesson -> {
            LessonProgressEntity progress = progressList.stream()
                    .filter(p -> p.getLesson().getId().equals(lesson.getId()))
                    .findFirst()
                    .orElse(null);

            return ProgressSummary.builder()
                    .lessonId(lesson.getId())
                    .lessonTitle(lesson.getTitle())
                    .sortOrder(lesson.getSortOrder())
                    .completed(progress != null && progress.getCompleted())
                    .completedAt(progress != null ? progress.getCompletedAt() : null)
                    .build();
        }).toList();
    }

    @Transactional
    public ProgressSummary updateLessonProgress(UUID lessonId, ProgressUpdate update) {
        UUID userId = currentUser.getId();

        LessonEntity lesson = lessonRepository.findById(lessonId)
                .orElseThrow(() -> new ResourceNotFoundException("Lesson not found"));

        EnrollmentEntity enrollment = enrollmentRepository.findByUserIdAndCourseId(userId, lesson.getCourse().getId())
                .orElseThrow(() -> new ResourceNotFoundException("Not enrolled in this course"));

        LessonProgressEntity progress = progressRepository
                .findByEnrollmentIdAndLessonId(enrollment.getId(), lessonId)
                .orElse(LessonProgressEntity.builder()
                        .enrollment(enrollment)
                        .lesson(lesson)
                        .completed(false)
                        .build());

        progress.setCompleted(update.getCompleted());
        progress.setCompletedAt(update.getCompleted() ? Instant.now() : null);

        progress = progressRepository.save(progress);

        return ProgressSummary.builder()
                .lessonId(lesson.getId())
                .lessonTitle(lesson.getTitle())
                .sortOrder(lesson.getSortOrder())
                .completed(progress.getCompleted())
                .completedAt(progress.getCompletedAt())
                .build();
    }
}


