package com.example.springboot_education.dtos.feedback;


import lombok.Data;

import java.util.List;

@Data
public class AdminDashboardDTO {
    private List<SentimentStatDTO> sentimentStats;
    private List<TopicStatDTO> topicStats;
}

