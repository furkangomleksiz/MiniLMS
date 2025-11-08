package com.example.lms.courses.dto;

import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateCourseRequest {

    private String title;

    private String description;

    private String category;

    @Min(value = 0, message = "Price must be non-negative")
    private Integer priceCents;

    private String thumbnailUrl;

    private Boolean isPublished;
}


