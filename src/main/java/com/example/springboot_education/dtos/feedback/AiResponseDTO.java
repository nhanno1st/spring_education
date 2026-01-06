package com.example.springboot_education.dtos.feedback;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AiResponseDTO {

    private boolean success;
    private String text;
    private Sentiment sentiment;
    private Topic topic;

    @Getter
    @Setter
    public static class Sentiment {
        @JsonProperty("label_id")
        private Integer labelId;
        private Double confidence;
    }

    @Getter
    @Setter
    public static class Topic {
        @JsonProperty("label_id")
        private Integer labelId;
        private Double confidence;
    }
}

