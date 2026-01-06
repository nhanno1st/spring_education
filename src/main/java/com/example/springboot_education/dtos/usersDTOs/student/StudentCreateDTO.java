package com.example.springboot_education.dtos.usersDTOs.student;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudentCreateDTO {

    @NotNull
    private Integer userId; // user đã tạo sẵn

    @Size(max = 100)
    private String major;

    private Integer schoolYear;
}
