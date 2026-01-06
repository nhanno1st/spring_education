package com.example.springboot_education.entities;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "feedback_analysis")
public class FeedbackAnalysis {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // ===== Gắn với feedback gốc =====
    @NotNull
    @OneToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "feedback_id", nullable = false, unique = true)
    private Feedback feedback;

    // ===== Kết quả AI =====
    @NotNull
    @Column(name = "sentiment", nullable = false)
    private Integer sentiment; 
    // 0 = Negative, 1 = Neutral, 2 = Positive

    @NotNull
    @Column(name = "topic", nullable = false)
    private Integer topic; 
    // 0 = Giảng dạy, 1 = Nội dung, 2 = Kỷ luật, 3 = Kết quả học tập

    @Column(name = "confidence")
    private Double confidence;

    // ===== Thời gian AI xử lý =====
    @Column(name = "analyzed_at")
    private Instant analyzedAt;

    @PrePersist
    protected void onAnalyze() {
        this.analyzedAt = Instant.now();
    }
}

