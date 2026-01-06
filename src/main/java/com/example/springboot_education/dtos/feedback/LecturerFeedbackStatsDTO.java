package com.example.springboot_education.dtos.feedback;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class LecturerFeedbackStatsDTO {
    private Integer lecturerId;
    private String lecturerName;
    private Long positive;
    private Long neutral;
    private Long negative;
    private Double avgScore;
    private Double stars;
}
