package com.example.lms.comments;

import com.example.lms.comments.dto.CommentDTO;
import com.example.lms.comments.dto.CreateCommentRequest;
import com.example.lms.common.CurrentUser;
import com.example.lms.common.ResourceNotFoundException;
import com.example.lms.lessons.LessonEntity;
import com.example.lms.lessons.LessonRepository;
import com.example.lms.users.UserEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;
    private final LessonRepository lessonRepository;
    private final CurrentUser currentUser;

    @Transactional(readOnly = true)
    public List<CommentDTO> getLessonComments(UUID lessonId) {
        // Verify lesson exists
        lessonRepository.findById(lessonId)
                .orElseThrow(() -> new ResourceNotFoundException("Lesson not found"));

        return commentRepository.findByLessonIdOrderByCreatedAtDesc(lessonId).stream()
                .map(this::toCommentDTO)
                .toList();
    }

    @Transactional
    public CommentDTO createComment(UUID lessonId, CreateCommentRequest request) {
        UserEntity user = currentUser.get();

        LessonEntity lesson = lessonRepository.findById(lessonId)
                .orElseThrow(() -> new ResourceNotFoundException("Lesson not found"));

        CommentEntity comment = CommentEntity.builder()
                .lesson(lesson)
                .user(user)
                .content(request.getContent())
                .build();

        comment = commentRepository.save(comment);

        return toCommentDTO(comment);
    }

    private CommentDTO toCommentDTO(CommentEntity comment) {
        return CommentDTO.builder()
                .id(comment.getId())
                .user(CommentDTO.CommentUser.builder()
                        .id(comment.getUser().getId())
                        .name(comment.getUser().getName())
                        .role(comment.getUser().getRole())
                        .build())
                .content(comment.getContent())
                .createdAt(comment.getCreatedAt())
                .build();
    }
}


