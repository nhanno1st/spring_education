package com.example.springboot_education.dtos.usersDTOs.teacher;


import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TeacherUpdateDTO {

    @Size(max = 100)
    private String degree;

    @Size(max = 100)
    private String specialization;

    private Integer experienceYears;
}
