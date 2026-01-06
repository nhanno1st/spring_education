package com.example.springboot_education.dtos.attendances;

import java.time.Instant;

import com.example.springboot_education.entities.Attendance.AttendanceStatus;

import lombok.Data;

@Data
public class AttendanceResponseDTO {
    private Integer id;
    private Integer studentId;
    private String studentName; // lấy từ Users.fullName chẳng hạn
    private Integer sessionId;
    private AttendanceStatus status;
    private String note;
    private Instant markedAt;
}
