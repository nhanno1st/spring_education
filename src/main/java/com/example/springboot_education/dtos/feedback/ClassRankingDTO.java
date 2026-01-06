package com.example.springboot_education.dtos.feedback;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClassRankingDTO {
    private Integer classId;
    private String className;
    private String teacherName;
    private Long positive;
    private Long neutral;
    private Long negative;
    private Double avgScore;
    private Double stars;
}
