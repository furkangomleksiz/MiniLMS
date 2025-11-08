package com.example.lms.lessons.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateLessonRequest {

    @NotBlank(message = "Title is required")
    private String title;

    private String content;

    private String videoUrl;

    @Min(value = 0, message = "Duration must be non-negative")
    private Integer durationSeconds;

    @Min(value = 0, message = "Sort order must be non-negative")
    private Integer sortOrder;
}


