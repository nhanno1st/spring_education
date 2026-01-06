package com.example.springboot_education.dtos.feedback;


import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SentimentStatDTO {
    private Integer sentiment; // 0,1,2
    private Long count;
}
