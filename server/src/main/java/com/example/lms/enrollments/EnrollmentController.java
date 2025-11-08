package com.example.lms.enrollments;

import com.example.lms.enrollments.dto.EnrollmentSummary;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/student")
@RequiredArgsConstructor
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    @PostMapping("/courses/{courseId}/enroll")
    public ResponseEntity<EnrollmentSummary> enrollInCourse(@PathVariable UUID courseId) {
        return ResponseEntity.ok(enrollmentService.enrollInCourse(courseId));
    }

    @GetMapping("/enrollments")
    public ResponseEntity<List<EnrollmentSummary>> getUserEnrollments() {
        return ResponseEntity.ok(enrollmentService.getUserEnrollments());
    }
}


