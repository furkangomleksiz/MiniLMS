package com.example.lms.progress.dto;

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
public class ProgressSummary {
    private UUID lessonId;
    private String lessonTitle;
    private Integer sortOrder;
    private Boolean completed;
    private Instant completedAt;
}


