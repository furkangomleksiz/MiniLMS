package com.example.lms.lessons;

import com.example.lms.lessons.dto.CreateLessonRequest;
import com.example.lms.lessons.dto.LessonDetail;
import com.example.lms.lessons.dto.LessonItem;
import com.example.lms.lessons.dto.UpdateLessonRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class LessonController {

    private final LessonService lessonService;

    // Public endpoints
    @GetMapping("/courses/{courseId}/lessons")
    public ResponseEntity<List<LessonItem>> getCourseLessons(@PathVariable UUID courseId) {
        return ResponseEntity.ok(lessonService.getCourseLessons(courseId));
    }

    @GetMapping("/lessons/{id}")
    public ResponseEntity<LessonDetail> getLessonDetail(@PathVariable UUID id) {
        return ResponseEntity.ok(lessonService.getLessonDetail(id));
    }

    // Instructor endpoints
    @PostMapping("/instructor/courses/{courseId}/lessons")
    public ResponseEntity<LessonDetail> createLesson(
            @PathVariable UUID courseId,
            @Valid @RequestBody CreateLessonRequest request
    ) {
        return ResponseEntity.ok(lessonService.createLesson(courseId, request));
    }

    @PutMapping("/instructor/lessons/{lessonId}")
    public ResponseEntity<LessonDetail> updateLesson(
            @PathVariable UUID lessonId,
            @Valid @RequestBody UpdateLessonRequest request
    ) {
        return ResponseEntity.ok(lessonService.updateLesson(lessonId, request));
    }

    @DeleteMapping("/instructor/lessons/{lessonId}")
    public ResponseEntity<Void> deleteLesson(@PathVariable UUID lessonId) {
        lessonService.deleteLesson(lessonId);
        return ResponseEntity.noContent().build();
    }
}


