package com.example.springboot_education.controllers.feedback;


import com.example.springboot_education.dtos.feedback.AdminDashboardDTO;
import com.example.springboot_education.dtos.feedback.ClassRankingDTO;
import com.example.springboot_education.services.feedback.FeedbackAnalysisService;

import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminDashboardController {

    private final FeedbackAnalysisService feedbackAnalysisService;

    // Admin xem dashboard toàn hệ thống
    @GetMapping("/dashboard")
    // @PreAuthorize("hasRole('ADMIN')")
    @PreAuthorize("hasAuthority('admin')")
    public ResponseEntity<AdminDashboardDTO> getAdminDashboard() {
        return ResponseEntity.ok(
                feedbackAnalysisService.getAdminDashboardStats()
        );
    }

    @GetMapping("/all")
    public Map<String, ?> getGlobalReport() {
        return feedbackAnalysisService.getSummaryAll();
    }

    @GetMapping("/lecturers")
    public ResponseEntity<?> getLecturerRanking() {
        return ResponseEntity.ok(feedbackAnalysisService.getTopLecturers());
    }

    @GetMapping("/ranking")
    public Map<String, List<ClassRankingDTO>> getClassRanking() {
        return feedbackAnalysisService.getClassRanking();
    }

}
