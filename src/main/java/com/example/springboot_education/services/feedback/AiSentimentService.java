package com.example.springboot_education.services.feedback;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.springboot_education.dtos.feedback.AiResponseDTO;
import com.example.springboot_education.dtos.feedback.AiResultDTO;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class AiSentimentService {

    @Value("${ai.server.url}")
    private String aiServerUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    public AiResultDTO analyze(String text) {

        // Request body
        Map<String, String> request = Map.of("text", text);

        AiResponseDTO response = restTemplate.postForObject(
                aiServerUrl + "/api/predict/both",
                request,
                AiResponseDTO.class
        );

        if (response == null || !response.isSuccess()) {
            throw new RuntimeException("AI analysis failed");
        }

        AiResultDTO result = new AiResultDTO();
        result.setSentiment(response.getSentiment().getLabelId());
        result.setTopic(response.getTopic().getLabelId());

        return result;
    }
}

