package com.example.springboot_education.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.sql.Timestamp;


@Getter
@Setter
@Entity
@Table(name = "students", uniqueConstraints = {
        @UniqueConstraint(columnNames = "student_code")
})
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    @JsonIgnore
    private Users user;

    @Size(max = 20)
    @Column(name = "student_code", nullable = false, length = 20)
    private String studentCode;

    @Size(max = 100)
    private String major;

    @Column(name = "school_year")
    private Integer schoolYear;

    

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private Timestamp createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private Timestamp updatedAt;

    public enum StudentStatus {
    ACTIVE,        // Đang học
    INACTIVE,      // Tạm dừng
    GRADUATED,     // Đã tốt nghiệp
    DROPPED_OUT    // Bỏ học
}
}