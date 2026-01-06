package com.example.springboot_education.dtos.feedback;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FeedbackListDTO {

    private Integer id;
    private String content;
    private Timestamp createdAt;
}