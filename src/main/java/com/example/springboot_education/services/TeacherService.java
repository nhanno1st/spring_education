package com.example.springboot_education.services;


import com.example.springboot_education.dtos.usersDTOs.teacher.TeacherCreateDTO;
import com.example.springboot_education.dtos.usersDTOs.teacher.TeacherResponseDTO;
import com.example.springboot_education.dtos.usersDTOs.teacher.TeacherUpdateDTO;
import com.example.springboot_education.entities.Teacher;
import com.example.springboot_education.entities.Users;

import com.example.springboot_education.repositories.TeacherRepository;
import com.example.springboot_education.repositories.UsersJpaRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class TeacherService {

    private final TeacherRepository teacherRepository;
    private final UsersJpaRepository userRepository;

    // ================= CREATE =================
    public TeacherResponseDTO create(TeacherCreateDTO dto) {

        Users user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Không cho 1 user có 2 teacher
        if (teacherRepository.existsByUser_Id(user.getId())) {
            throw new RuntimeException("User already has a teacher profile");
        }

        Teacher teacher = new Teacher();
        teacher.setUser(user);
        teacher.setDegree(dto.getDegree());
        teacher.setSpecialization(dto.getSpecialization());
        teacher.setExperienceYears(dto.getExperienceYears());

        teacherRepository.save(teacher);

        return toResponseDTO(teacher);
    }

    // ================= UPDATE =================
    public TeacherResponseDTO updateByUserId(Integer userId, TeacherUpdateDTO dto) {

        Teacher teacher = teacherRepository.findByUser_Id(userId)
                .orElseThrow(() -> new RuntimeException("Teacher profile not found"));

        if (dto.getDegree() != null) {
            teacher.setDegree(dto.getDegree());
        }

        if (dto.getSpecialization() != null) {
            teacher.setSpecialization(dto.getSpecialization());
        }

        if (dto.getExperienceYears() != null) {
            teacher.setExperienceYears(dto.getExperienceYears());
        }

        return toResponseDTO(teacher);
    }

    // ================= DELETE =================
   @Transactional
    public void deleteByUserId(Integer userId) {

        if (!teacherRepository.existsByUser_Id(userId)) {
            throw new RuntimeException("Teacher profile not found");
        }

        teacherRepository.deleteByUserId(userId);
    }


    // ================= GET =================
    @Transactional(readOnly = true)
    public TeacherResponseDTO getByUserId(Integer userId) {

        Teacher teacher = teacherRepository.findByUser_Id(userId)
                .orElseThrow(() -> new RuntimeException("Teacher profile not found"));

        return toResponseDTO(teacher);
    }

    @Transactional(readOnly = true)
    public List<TeacherResponseDTO> getAll() {

        return teacherRepository.findAll()
                .stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    // ================= DTO CONVERTER =================
    private TeacherResponseDTO toResponseDTO(Teacher teacher) {

        TeacherResponseDTO dto = new TeacherResponseDTO();
        dto.setId(teacher.getId());
        dto.setUserId(teacher.getUser().getId());
        dto.setFullName(teacher.getUser().getFullName());
        dto.setEmail(teacher.getUser().getEmail());

        dto.setDegree(teacher.getDegree());
        dto.setSpecialization(teacher.getSpecialization());
        dto.setExperienceYears(teacher.getExperienceYears());

        dto.setCreatedAt(teacher.getCreatedAt());
        dto.setUpdatedAt(teacher.getUpdatedAt());

        return dto;
    }
}

