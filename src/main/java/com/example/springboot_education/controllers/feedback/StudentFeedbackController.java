package com.example.springboot_education.controllers.feedback;

import com.example.springboot_education.dtos.feedback.CreateFeedbackDTO;
import com.example.springboot_education.services.feedback.FeedbackService;
import com.example.springboot_education.untils.JwtTokenUtil;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/student")
@RequiredArgsConstructor
public class StudentFeedbackController {

    private final FeedbackService feedbackService;
    private final JwtTokenUtil jwtTokenUtil;

    @PostMapping("/classes/{classId}/feedback")
    @PreAuthorize("hasAuthority('student')")
    public ResponseEntity<String> submitFeedback(
            @PathVariable Integer classId,
            @RequestBody CreateFeedbackDTO dto,
            HttpServletRequest request
    ) {
        String authHeader = request.getHeader("Authorization");

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return ResponseEntity.status(401).body("Missing or invalid Authorization header");
        }

        String token = authHeader.substring(7); // bỏ "Bearer "

        Integer userId = jwtTokenUtil.getUserIdFromToken(token);

        feedbackService.submitFeedback(userId, classId, dto);

        return ResponseEntity.ok("Feedback submitted successfully");
    }
}
