package com.example.lms.lessons;

import com.example.lms.common.CurrentUser;
import com.example.lms.common.ResourceNotFoundException;
import com.example.lms.courses.CourseEntity;
import com.example.lms.courses.CourseRepository;
import com.example.lms.lessons.dto.CreateLessonRequest;
import com.example.lms.lessons.dto.LessonDetail;
import com.example.lms.lessons.dto.LessonItem;
import com.example.lms.lessons.dto.UpdateLessonRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class LessonService {

    private final LessonRepository lessonRepository;
    private final CourseRepository courseRepository;
    private final CurrentUser currentUser;

    @Transactional(readOnly = true)
    public List<LessonItem> getCourseLessons(UUID courseId) {
        // Verify course exists
        courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));

        return lessonRepository.findByCourseIdOrderBySortOrder(courseId).stream()
                .map(this::toLessonItem)
                .toList();
    }

    @Transactional(readOnly = true)
    public LessonDetail getLessonDetail(UUID lessonId) {
        LessonEntity lesson = lessonRepository.findById(lessonId)
                .orElseThrow(() -> new ResourceNotFoundException("Lesson not found"));

        return toLessonDetail(lesson);
    }

    @Transactional
    public LessonDetail createLesson(UUID courseId, CreateLessonRequest request) {
        CourseEntity course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));

        // Verify ownership
        if (!course.getInstructor().getId().equals(currentUser.getId()) && !currentUser.isAdmin()) {
            throw new IllegalArgumentException("You don't have permission to add lessons to this course");
        }

        // Set default sort order if not provided
        Integer sortOrder = request.getSortOrder();
        if (sortOrder == null) {
            long maxOrder = lessonRepository.countByCourseId(courseId);
            sortOrder = (int) maxOrder + 1;
        }

        LessonEntity lesson = LessonEntity.builder()
                .course(course)
                .title(request.getTitle())
                .content(request.getContent())
                .videoUrl(request.getVideoUrl())
                .durationSeconds(request.getDurationSeconds())
                .sortOrder(sortOrder)
                .build();

        lesson = lessonRepository.save(lesson);

        return toLessonDetail(lesson);
    }

    @Transactional
    public LessonDetail updateLesson(UUID lessonId, UpdateLessonRequest request) {
        LessonEntity lesson = lessonRepository.findById(lessonId)
                .orElseThrow(() -> new ResourceNotFoundException("Lesson not found"));

        // Verify ownership
        if (!lesson.getCourse().getInstructor().getId().equals(currentUser.getId()) && !currentUser.isAdmin()) {
            throw new IllegalArgumentException("You don't have permission to update this lesson");
        }

        if (request.getTitle() != null) {
            lesson.setTitle(request.getTitle());
        }
        if (request.getContent() != null) {
            lesson.setContent(request.getContent());
        }
        if (request.getVideoUrl() != null) {
            lesson.setVideoUrl(request.getVideoUrl());
        }
        if (request.getDurationSeconds() != null) {
            lesson.setDurationSeconds(request.getDurationSeconds());
        }
        if (request.getSortOrder() != null) {
            lesson.setSortOrder(request.getSortOrder());
        }

        lessonRepository.save(lesson);

        return toLessonDetail(lesson);
    }

    @Transactional
    public void deleteLesson(UUID lessonId) {
        LessonEntity lesson = lessonRepository.findById(lessonId)
                .orElseThrow(() -> new ResourceNotFoundException("Lesson not found"));

        // Verify ownership
        if (!lesson.getCourse().getInstructor().getId().equals(currentUser.getId()) && !currentUser.isAdmin()) {
            throw new IllegalArgumentException("You don't have permission to delete this lesson");
        }

        lessonRepository.delete(lesson);
    }

    private LessonItem toLessonItem(LessonEntity lesson) {
        return LessonItem.builder()
                .id(lesson.getId())
                .title(lesson.getTitle())
                .durationSeconds(lesson.getDurationSeconds())
                .sortOrder(lesson.getSortOrder())
                .videoUrl(lesson.getVideoUrl())
                .build();
    }

    private LessonDetail toLessonDetail(LessonEntity lesson) {
        return LessonDetail.builder()
                .id(lesson.getId())
                .courseId(lesson.getCourse().getId())
                .title(lesson.getTitle())
                .content(lesson.getContent())
                .videoUrl(lesson.getVideoUrl())
                .filePath(lesson.getFilePath())
                .durationSeconds(lesson.getDurationSeconds())
                .sortOrder(lesson.getSortOrder())
                .build();
    }
}


