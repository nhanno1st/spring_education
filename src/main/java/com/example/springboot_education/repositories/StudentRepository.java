package com.example.springboot_education.repositories;

import com.example.springboot_education.entities.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.data.repository.query.Param;


import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {

    // Tìm student theo user_id
    Optional<Student> findByUser_Id(Integer userId);

    // Tìm student theo mã sinh viên
    Optional<Student> findByStudentCode(String studentCode);

    // Kiểm tra tồn tại student theo user
    boolean existsByUser_Id(Integer userId);


    void deleteByUser_Id(Integer userId); // CÓ THỂ DÙNG vì delete(entity) là chính

    @Modifying
    @Query("DELETE FROM Student s WHERE s.user.id = :userId")
    void deleteByUserId(@Param("userId") Integer userId);
}

