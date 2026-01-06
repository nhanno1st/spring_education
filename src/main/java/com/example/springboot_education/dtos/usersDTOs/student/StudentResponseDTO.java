package com.example.springboot_education.dtos.usersDTOs.student;


import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp;


@Getter
@Setter
public class StudentResponseDTO {

    private Integer id;
    private Integer userId;
    private String fullName;
    private String email;

    private String studentCode;
    private String major;
    private Integer schoolYear;


    private Timestamp createdAt;
    private Timestamp updatedAt;
}

