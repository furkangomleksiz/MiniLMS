package com.example.lms.courses;

import com.example.lms.common.PageResponse;
import com.example.lms.courses.dto.CourseDetail;
import com.example.lms.courses.dto.CourseListItem;
import com.example.lms.courses.dto.CreateCourseRequest;
import com.example.lms.courses.dto.UpdateCourseRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    // Public endpoints
    @GetMapping("/courses")
    public ResponseEntity<PageResponse<CourseListItem>> searchCourses(
            @RequestParam(defaultValue = "") String search,
            @RequestParam(defaultValue = "") String category,
            @RequestParam(defaultValue = "") String instructorId,
            @RequestParam(defaultValue = "true") boolean publishedOnly,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "created_at") String sort,
            @RequestParam(defaultValue = "desc") String direction
    ) {
        Sort.Direction sortDirection = direction.equalsIgnoreCase("asc") ? Sort.Direction.ASC : Sort.Direction.DESC;
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by(sortDirection, sort));
        
        // Convert instructorId from String to UUID if provided
        UUID instructorUuid = instructorId.isBlank() ? null : UUID.fromString(instructorId);
        
        return ResponseEntity.ok(courseService.searchCourses(search, category, instructorUuid, publishedOnly, pageRequest));
    }

    @GetMapping("/courses/{id}")
    public ResponseEntity<CourseDetail> getCourseDetail(@PathVariable UUID id) {
        return ResponseEntity.ok(courseService.getCourseDetail(id));
    }

    // Instructor endpoints
    @GetMapping("/instructor/courses")
    public ResponseEntity<List<CourseListItem>> getInstructorCourses() {
        return ResponseEntity.ok(courseService.getInstructorCourses());
    }

    @PostMapping("/instructor/courses")
    public ResponseEntity<CourseDetail> createCourse(@Valid @RequestBody CreateCourseRequest request) {
        return ResponseEntity.ok(courseService.createCourse(request));
    }

    @PutMapping("/instructor/courses/{id}")
    public ResponseEntity<CourseDetail> updateCourse(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateCourseRequest request
    ) {
        return ResponseEntity.ok(courseService.updateCourse(id, request));
    }

    @DeleteMapping("/instructor/courses/{id}")
    public ResponseEntity<Void> deleteCourse(@PathVariable UUID id) {
        courseService.deleteCourse(id);
        return ResponseEntity.noContent().build();
    }
}


