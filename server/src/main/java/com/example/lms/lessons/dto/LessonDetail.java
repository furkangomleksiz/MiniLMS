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
public class LessonDetail {
    private UUID id;
    private UUID courseId;
    private String title;
    private String content;
    private String videoUrl;
    private String filePath;
    private Integer durationSeconds;
    private Integer sortOrder;
}


