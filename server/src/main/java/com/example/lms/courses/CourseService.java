package com.example.lms.courses;

import com.example.lms.common.ConflictException;
import com.example.lms.common.CurrentUser;
import com.example.lms.common.PageResponse;
import com.example.lms.common.ResourceNotFoundException;
import com.example.lms.courses.dto.CourseDetail;
import com.example.lms.courses.dto.CourseListItem;
import com.example.lms.courses.dto.CreateCourseRequest;
import com.example.lms.courses.dto.UpdateCourseRequest;
import com.example.lms.lessons.LessonRepository;
import com.example.lms.users.UserEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.Normalizer;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Pattern;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;
    private final LessonRepository lessonRepository;
    private final CurrentUser currentUser;

    private static final Pattern NONLATIN = Pattern.compile("[^\\w-]");
    private static final Pattern WHITESPACE = Pattern.compile("[\\s]");

    @Transactional(readOnly = true)
    public PageResponse<CourseListItem> searchCourses(
            String search,
            String category,
            UUID instructorId,
            boolean publishedOnly,
            Pageable pageable
    ) {
        Page<CourseEntity> coursePage = courseRepository.searchCourses(
                search,
                category,
                instructorId,
                publishedOnly,
                pageable
        );

        List<CourseListItem> items = coursePage.getContent().stream()
                .map(this::toCourseListItem)
                .toList();

        return PageResponse.<CourseListItem>builder()
                .items(items)
                .total(coursePage.getTotalElements())
                .page(coursePage.getNumber())
                .size(coursePage.getSize())
                .pages(coursePage.getTotalPages())
                .build();
    }

    @Transactional(readOnly = true)
    public CourseDetail getCourseDetail(UUID courseId) {
        CourseEntity course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));

        long lessonsCount = lessonRepository.countByCourseId(courseId);
        long enrolledCount = courseRepository.countEnrollments(courseId);

        return CourseDetail.builder()
                .id(course.getId())
                .title(course.getTitle())
                .slug(course.getSlug())
                .description(course.getDescription())
                .category(course.getCategory())
                .priceCents(course.getPriceCents())
                .thumbnailUrl(course.getThumbnailUrl())
                .instructor(CourseListItem.InstructorInfo.builder()
                        .id(course.getInstructor().getId())
                        .name(course.getInstructor().getName())
                        .build())
                .isPublished(course.getIsPublished())
                .createdAt(course.getCreatedAt())
                .lessonsCount(lessonsCount)
                .enrolledCount(enrolledCount)
                .build();
    }

    @Transactional
    public CourseDetail createCourse(CreateCourseRequest request) {
        UserEntity instructor = currentUser.get();

        String slug = generateSlug(request.getTitle());
        
        // Ensure unique slug
        String finalSlug = slug;
        int counter = 1;
        while (courseRepository.existsBySlug(finalSlug)) {
            finalSlug = slug + "-" + counter++;
        }

        CourseEntity course = CourseEntity.builder()
                .title(request.getTitle())
                .slug(finalSlug)
                .description(request.getDescription())
                .category(request.getCategory())
                .priceCents(request.getPriceCents())
                .thumbnailUrl(request.getThumbnailUrl())
                .instructor(instructor)
                .isPublished(request.getIsPublished() != null ? request.getIsPublished() : false)
                .build();

        course = courseRepository.save(course);

        return getCourseDetail(course.getId());
    }

    @Transactional
    public CourseDetail updateCourse(UUID courseId, UpdateCourseRequest request) {
        CourseEntity course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));

        // Verify ownership
        if (!course.getInstructor().getId().equals(currentUser.getId()) && !currentUser.isAdmin()) {
            throw new IllegalArgumentException("You don't have permission to update this course");
        }

        if (request.getTitle() != null) {
            course.setTitle(request.getTitle());
            // Regenerate slug if title changes
            String newSlug = generateSlug(request.getTitle());
            if (!newSlug.equals(course.getSlug())) {
                // Ensure unique slug (same logic as createCourse)
                String finalSlug = newSlug;
                int counter = 1;
                while (courseRepository.existsBySlug(finalSlug) && !finalSlug.equals(course.getSlug())) {
                    finalSlug = newSlug + "-" + counter++;
                }
                course.setSlug(finalSlug);
            }
        }
        if (request.getDescription() != null) {
            course.setDescription(request.getDescription());
        }
        if (request.getCategory() != null) {
            course.setCategory(request.getCategory());
        }
        if (request.getPriceCents() != null) {
            course.setPriceCents(request.getPriceCents());
        }
        if (request.getThumbnailUrl() != null) {
            course.setThumbnailUrl(request.getThumbnailUrl());
        }
        if (request.getIsPublished() != null) {
            course.setIsPublished(request.getIsPublished());
        }

        courseRepository.save(course);

        return getCourseDetail(courseId);
    }

    @Transactional
    public CourseDetail toggleCoursePublishStatus(UUID courseId) {
        CourseEntity course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));

        // Admin can toggle any course, instructors can only toggle their own
        if (!course.getInstructor().getId().equals(currentUser.getId()) && !currentUser.isAdmin()) {
            throw new IllegalArgumentException("You don't have permission to update this course");
        }

        course.setIsPublished(!course.getIsPublished());
        courseRepository.save(course);

        return getCourseDetail(courseId);
    }

    @Transactional
    public void deleteCourse(UUID courseId) {
        CourseEntity course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));

        // Verify ownership
        if (!course.getInstructor().getId().equals(currentUser.getId()) && !currentUser.isAdmin()) {
            throw new IllegalArgumentException("You don't have permission to delete this course");
        }

        courseRepository.delete(course);
    }

    @Transactional(readOnly = true)
    public List<CourseListItem> getInstructorCourses() {
        UUID instructorId = currentUser.getId();
        return courseRepository.findByInstructorId(instructorId).stream()
                .map(this::toCourseListItem)
                .toList();
    }

    private CourseListItem toCourseListItem(CourseEntity course) {
        return CourseListItem.builder()
                .id(course.getId())
                .title(course.getTitle())
                .slug(course.getSlug())
                .category(course.getCategory())
                .priceCents(course.getPriceCents())
                .thumbnailUrl(course.getThumbnailUrl())
                .instructor(CourseListItem.InstructorInfo.builder()
                        .id(course.getInstructor().getId())
                        .name(course.getInstructor().getName())
                        .build())
                .isPublished(course.getIsPublished())
                .createdAt(course.getCreatedAt())
                .build();
    }

    private String generateSlug(String input) {
        String nowhitespace = WHITESPACE.matcher(input).replaceAll("-");
        String normalized = Normalizer.normalize(nowhitespace, Normalizer.Form.NFD);
        String slug = NONLATIN.matcher(normalized).replaceAll("");
        return slug.toLowerCase(Locale.ENGLISH);
    }
}


