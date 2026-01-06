package com.example.springboot_education.dtos.feedback;


import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TopicStatDTO {
    private Integer topic; // 0,1,2,3
    private Long count;
}

