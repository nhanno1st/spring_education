package com.example.springboot_education.repositories;

import com.example.springboot_education.entities.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.data.repository.query.Param;


import java.util.Optional;

@Repository
public interface TeacherRepository extends JpaRepository<Teacher, Integer> {

    // Tìm teacher theo user_id
    Optional<Teacher> findByUser_Id(Integer userId);

    // Kiểm tra tồn tại teacher theo user
    boolean existsByUser_Id(Integer userId);

    void deleteByUser_Id(Integer userId);

    @Modifying
    @Query("DELETE FROM Teacher t WHERE t.user.id = :userId")
    void deleteByUserId(@Param("userId") Integer userId);
}
