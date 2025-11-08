package com.example.lms.admin;

import com.example.lms.auth.UserDTO;
import com.example.lms.courses.dto.CourseDetail;
import com.example.lms.courses.CourseService;
import com.example.lms.users.Role;
import com.example.lms.users.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/admin")
@RequiredArgsConstructor
public class AdminController {

    private final UserService userService;
    private final CourseService courseService;

    @GetMapping("/users")
    public ResponseEntity<List<UserDTO>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @PatchMapping("/users/{id}/role")
    public ResponseEntity<UserDTO> changeUserRole(
            @PathVariable UUID id,
            @RequestBody ChangeRoleRequest request
    ) {
        return ResponseEntity.ok(userService.changeUserRole(id, request.role()));
    }

    @PatchMapping("/courses/{id}/publish")
    public ResponseEntity<CourseDetail> togglePublish(@PathVariable UUID id) {
        return ResponseEntity.ok(courseService.toggleCoursePublishStatus(id));
    }

    @DeleteMapping("/courses/{id}")
    public ResponseEntity<Void> deleteCourse(@PathVariable UUID id) {
        courseService.deleteCourse(id);
        return ResponseEntity.noContent().build();
    }

    public record ChangeRoleRequest(Role role) {}
}


