package com.example.springboot_education.services;


import com.example.springboot_education.dtos.usersDTOs.student.StudentCreateDTO;
import com.example.springboot_education.dtos.usersDTOs.student.StudentResponseDTO;
import com.example.springboot_education.dtos.usersDTOs.student.StudentUpdateDTO;
import com.example.springboot_education.entities.Student;
import com.example.springboot_education.entities.Users;

import com.example.springboot_education.repositories.StudentRepository;
import com.example.springboot_education.repositories.UsersJpaRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Year;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class StudentService {

    private final StudentRepository studentRepository;
    private final UsersJpaRepository userRepository;

    // ================= CREATE =================
    public StudentResponseDTO create(StudentCreateDTO dto) {

        Users user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (studentRepository.existsByUser_Id(user.getId())) {
            throw new RuntimeException("User already has a student profile");
        }

        Student student = new Student();
        student.setUser(user);
        student.setMajor(dto.getMajor());
        student.setSchoolYear(dto.getSchoolYear());


        // SAVE trước để có ID
        student = studentRepository.save(student);

        String studentCode = "SV" + Year.now().getValue() + student.getId();
        student.setStudentCode(studentCode);

        return toResponseDTO(student);
    }

    // ================= UPDATE =================
    public StudentResponseDTO updateByUserId(Integer userId, StudentUpdateDTO dto) {

    Student student = studentRepository.findByUser_Id(userId)
            .orElseThrow(() -> new RuntimeException("Student profile not found"));

    if (dto.getMajor() != null) {
        student.setMajor(dto.getMajor());
    }

    if (dto.getSchoolYear() != null) {
        student.setSchoolYear(dto.getSchoolYear());
    }

    return toResponseDTO(student);
}

    // ================= DELETE =================
   @Transactional
    public void deleteByUserId(Integer userId) {

        if (!studentRepository.existsByUser_Id(userId)) {
            throw new RuntimeException("Teacher profile not found");
        }

        studentRepository.deleteByUserId(userId);
    }

    // ================= GET =================
    @Transactional(readOnly = true)
public StudentResponseDTO getByUserId(Integer userId) {

    Student student = studentRepository.findByUser_Id(userId)
            .orElseThrow(() -> new RuntimeException("Student profile not found"));

    return toResponseDTO(student);
}

    @Transactional(readOnly = true)
    public List<StudentResponseDTO> getAll() {

        return studentRepository.findAll()
                .stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    // ================= DTO CONVERTER =================
    private StudentResponseDTO toResponseDTO(Student student) {

        StudentResponseDTO dto = new StudentResponseDTO();
        dto.setId(student.getId());
        dto.setUserId(student.getUser().getId());
        dto.setFullName(student.getUser().getFullName());
        dto.setEmail(student.getUser().getEmail());

        dto.setStudentCode(student.getStudentCode());
        dto.setMajor(student.getMajor());
        dto.setSchoolYear(student.getSchoolYear());

        dto.setCreatedAt(student.getCreatedAt());
        dto.setUpdatedAt(student.getUpdatedAt());

        return dto;
    }

    // ================= STUDENT CODE GENERATOR =================
    private String generateStudentCode() {

        int year = Year.now().getValue();
        long count = studentRepository.count() + 1;

        return String.format("SV%d%04d", year, count);
    }
}

