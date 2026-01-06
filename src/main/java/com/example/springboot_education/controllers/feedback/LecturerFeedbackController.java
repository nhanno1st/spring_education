package com.example.springboot_education.controllers.feedback;

import com.example.springboot_education.dtos.feedback.ClassFeedbackSummaryDTO;
import com.example.springboot_education.services.feedback.FeedbackAnalysisService;

import lombok.RequiredArgsConstructor;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/lecturer")
@RequiredArgsConstructor
public class LecturerFeedbackController {

    private final FeedbackAnalysisService feedbackAnalysisService;

    // Giáo viên xem thống kê feedback của 1 lớp
    @GetMapping("/classes/{id}/feedback-summary")
    @PreAuthorize("hasAnyAuthority('teacher','admin')")
    public ResponseEntity<ClassFeedbackSummaryDTO> getFeedbackSummaryByClass(
            @PathVariable("id") Integer classId
    ) {
        return ResponseEntity.ok(
                feedbackAnalysisService.getFeedbackSummaryByClass(classId)
        );
    }
    @GetMapping("/classes/{classId}/feedbacks")
    @PreAuthorize("hasAnyAuthority('teacher','admin')")
    public ResponseEntity<?> getFeedbackOfClass(@PathVariable("classId") Integer classId) {
        return ResponseEntity.ok(feedbackAnalysisService.getFeedbackList(classId));
    }
    @GetMapping("/{classId}")
    public Map<String, ?> getReport(@PathVariable("classId") Integer classId) {
        return feedbackAnalysisService.getSummaryByClass(classId);
    }
}

