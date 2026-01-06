package com.example.springboot_education.controllers;

import com.example.springboot_education.dtos.usersDTOs.teacher.TeacherCreateDTO;
import com.example.springboot_education.dtos.usersDTOs.teacher.TeacherResponseDTO;
import com.example.springboot_education.dtos.usersDTOs.teacher.TeacherUpdateDTO;
import com.example.springboot_education.services.TeacherService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/teachers")
@RequiredArgsConstructor
public class TeacherController {

    private final TeacherService teacherService;

    // ================= CREATE =================
    @PostMapping
    public ResponseEntity<TeacherResponseDTO> create(
            @Valid @RequestBody TeacherCreateDTO dto
    ) {
        return new ResponseEntity<>(
                teacherService.create(dto),
                HttpStatus.CREATED
        );
    }

    // ================= UPDATE =================
    @GetMapping("/user/{userId}")
    public ResponseEntity<TeacherResponseDTO> getByUserId(
            @PathVariable Integer userId
    ) {
        return ResponseEntity.ok(
                teacherService.getByUserId(userId)
        );
    }

    @PutMapping("/user/{userId}")
    public ResponseEntity<TeacherResponseDTO> updateByUserId(
            @PathVariable Integer userId,
            @RequestBody TeacherUpdateDTO dto
    ) {
        return ResponseEntity.ok(
                teacherService.updateByUserId(userId, dto)
        );
    }

    @DeleteMapping("/user/{userId}")
    public ResponseEntity<Void> deleteByUserId(
            @PathVariable Integer userId
    ) {
        teacherService.deleteByUserId(userId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<TeacherResponseDTO>> getAll() {
        return ResponseEntity.ok(
                teacherService.getAll()
        );
    }
}

