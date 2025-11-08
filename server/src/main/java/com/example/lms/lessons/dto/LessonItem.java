package com.example.lms.lessons.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LessonItem {
    private UUID id;
    private String title;
    private Integer durationSeconds;
    private Integer sortOrder;
    private String videoUrl;
}


