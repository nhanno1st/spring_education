package com.example.springboot_education.dtos.feedback;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AiResultDTO {

    private Integer sentiment; // label_id
    private Integer topic;     // label_id
}

