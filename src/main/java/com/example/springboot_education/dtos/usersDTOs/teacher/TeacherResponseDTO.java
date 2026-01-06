package com.example.springboot_education.dtos.usersDTOs.teacher;


import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp;


@Getter
@Setter
public class TeacherResponseDTO {

    private Integer id;
    private Integer userId;
    private String fullName;
    private String email;

    private String degree;
    private String specialization;
    private Integer experienceYears;

    private Timestamp createdAt;
    private Timestamp updatedAt;
}

