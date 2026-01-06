package com.example.springboot_education.dtos.feedback;


import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateFeedbackDTO {

    @NotBlank
    private String content; // nội dung feedback
}

