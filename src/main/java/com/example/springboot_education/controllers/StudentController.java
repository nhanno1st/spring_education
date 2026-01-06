package com.example.springboot_education.controllers;

import com.example.springboot_education.dtos.usersDTOs.student.StudentCreateDTO;
import com.example.springboot_education.dtos.usersDTOs.student.StudentResponseDTO;
import com.example.springboot_education.dtos.usersDTOs.student.StudentUpdateDTO;
import com.example.springboot_education.services.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    // ================= CREATE =================
    @PostMapping
    public ResponseEntity<StudentResponseDTO> create(
            @Valid @RequestBody StudentCreateDTO dto
    ) {
        return new ResponseEntity<>(
                studentService.create(dto),
                HttpStatus.CREATED
        );
    }

    // ================= UPDATE =================
    @GetMapping("/user/{userId}")
    public ResponseEntity<StudentResponseDTO> getByUserId(
            @PathVariable Integer userId
    ) {
        return ResponseEntity.ok(
                studentService.getByUserId(userId)
        );
    }

    @PutMapping("/user/{userId}")
    public ResponseEntity<StudentResponseDTO> updateByUserId(
            @PathVariable Integer userId,
            @RequestBody StudentUpdateDTO dto
    ) {
        return ResponseEntity.ok(
                studentService.updateByUserId(userId, dto)
        );
    }

    @DeleteMapping("/user/{userId}")
    public ResponseEntity<Void> deleteByUserId(
            @PathVariable Integer userId
    ) {
        studentService.deleteByUserId(userId);
        return ResponseEntity.noContent().build();
    }
    @GetMapping
    public ResponseEntity<List<StudentResponseDTO>> getAll() {
        return ResponseEntity.ok(
                studentService.getAll()
        );
    }
}

