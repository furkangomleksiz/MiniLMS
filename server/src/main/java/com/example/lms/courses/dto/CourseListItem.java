package com.example.lms.courses.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.time.Instant;
import java.util.UUID;

@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class CourseListItem {
    private UUID id;
    private String title;
    private String slug;
    private String category;
    private Integer priceCents;
    private String thumbnailUrl;
    private InstructorInfo instructor;
    private Boolean isPublished;
    private Instant createdAt;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class InstructorInfo {
        private UUID id;
        private String name;
    }
}


