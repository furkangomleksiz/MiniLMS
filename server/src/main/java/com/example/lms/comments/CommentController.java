package com.example.lms.comments;

import com.example.lms.comments.dto.CommentDTO;
import com.example.lms.comments.dto.CreateCommentRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    @GetMapping("/lessons/{lessonId}/comments")
    public ResponseEntity<List<CommentDTO>> getLessonComments(@PathVariable UUID lessonId) {
        return ResponseEntity.ok(commentService.getLessonComments(lessonId));
    }

    @PostMapping("/lessons/{lessonId}/comments")
    public ResponseEntity<CommentDTO> createComment(
            @PathVariable UUID lessonId,
            @Valid @RequestBody CreateCommentRequest request
    ) {
        return ResponseEntity.ok(commentService.createComment(lessonId, request));
    }
}


