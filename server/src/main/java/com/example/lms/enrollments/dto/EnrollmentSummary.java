package com.example.lms.enrollments.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EnrollmentSummary {
    private UUID id;
    private UUID courseId;
    private String courseTitle;
    private String courseSlug;
    private String courseThumbnailUrl;
    private Instant enrolledAt;
}


