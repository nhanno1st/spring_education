package com.example.springboot_education.dtos.usersDTOs.student;


import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudentUpdateDTO {

    @Size(max = 100)
    private String major;

    private Integer schoolYear;
}

