package com.example.springboot_education.repositories;


import com.example.springboot_education.entities.Feedback;
import com.example.springboot_education.entities.ClassEntity;
import com.example.springboot_education.entities.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FeedbackRepository extends JpaRepository<Feedback, Integer> {

    // Tất cả feedback của 1 lớp
    List<Feedback> findByClassEntity(ClassEntity classEntity);

    // Feedback của 1 sinh viên
    List<Feedback> findByStudent(Student student);

    // Feedback của 1 lớp + 1 sinh viên (tránh spam)
    boolean existsByStudentAndClassEntity(Student student, ClassEntity classEntity);
}

