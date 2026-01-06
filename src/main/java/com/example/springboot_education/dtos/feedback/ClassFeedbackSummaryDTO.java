package com.example.springboot_education.dtos.feedback;


import lombok.Data;

import java.util.List;

@Data
public class ClassFeedbackSummaryDTO {
    private Integer classId;
    private List<SentimentStatDTO> sentimentStats;
    private List<TopicStatDTO> topicStats;
}
