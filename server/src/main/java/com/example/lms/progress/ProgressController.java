package com.example.lms.progress;

import com.example.lms.progress.dto.ProgressSummary;
import com.example.lms.progress.dto.ProgressUpdate;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/student")
@RequiredArgsConstructor
public class ProgressController {

    private final ProgressService progressService;

    @GetMapping("/courses/{courseId}/progress")
    public ResponseEntity<List<ProgressSummary>> getCourseProgress(@PathVariable UUID courseId) {
        return ResponseEntity.ok(progressService.getCourseProgress(courseId));
    }

    @PatchMapping("/lessons/{lessonId}/progress")
    public ResponseEntity<ProgressSummary> updateLessonProgress(
            @PathVariable UUID lessonId,
            @Valid @RequestBody ProgressUpdate update
    ) {
        return ResponseEntity.ok(progressService.updateLessonProgress(lessonId, update));
    }
}


