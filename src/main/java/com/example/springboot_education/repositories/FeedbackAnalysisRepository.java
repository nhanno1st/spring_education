package com.example.springboot_education.repositories;

import com.example.springboot_education.entities.FeedbackAnalysis;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface FeedbackAnalysisRepository extends JpaRepository<FeedbackAnalysis, Integer> {

    // ======================
    // GIÁO VIÊN – THEO LỚP
    // ======================

    // Đếm theo sentiment của 1 lớp
    @Query("""
        SELECT fa.sentiment, COUNT(fa)
        FROM FeedbackAnalysis fa
        JOIN fa.feedback f
        WHERE f.classEntity.id = :classId
        GROUP BY fa.sentiment
    """)
    List<Object[]> countBySentimentInClass(@Param("classId") Integer classId);

    // Đếm theo topic của 1 lớp
    @Query("""
        SELECT fa.topic, COUNT(fa)
        FROM FeedbackAnalysis fa
        JOIN fa.feedback f
        WHERE f.classEntity.id = :classId
        GROUP BY fa.topic
    """)
    List<Object[]> countByTopicInClass(@Param("classId") Integer classId);

    // Lấy feedback tiêu cực của 1 lớp
    @Query("""
        SELECT fa
        FROM FeedbackAnalysis fa
        JOIN fa.feedback f
        WHERE f.classEntity.id = :classId
          AND fa.sentiment = 0
    """)
    List<FeedbackAnalysis> findNegativeFeedbackInClass(@Param("classId") Integer classId);

    // ======================
    // ADMIN – TOÀN HỆ THỐNG
    // ======================

    // Đếm sentiment toàn hệ thống
    @Query("""
        SELECT fa.sentiment, COUNT(fa)
        FROM FeedbackAnalysis fa
        GROUP BY fa.sentiment
    """)
    List<Object[]> countSentimentSystemWide();

    // Đếm topic toàn hệ thống
    @Query("""
        SELECT fa.topic, COUNT(fa)
        FROM FeedbackAnalysis fa
        GROUP BY fa.topic
    """)
    List<Object[]> countTopicSystemWide();

    // ======================
    // ADMIN – THEO GIÁO VIÊN
    // ======================

    // Đếm sentiment theo giáo viên
    @Query("""
        SELECT fa.sentiment, COUNT(fa)
        FROM FeedbackAnalysis fa
        JOIN fa.feedback f
        JOIN f.classEntity c
        WHERE c.teacher.id = :teacherId
        GROUP BY fa.sentiment
    """)
    List<Object[]> countSentimentByTeacher(@Param("teacherId") Integer teacherId);

    // ======================
    // ADMIN – THEO MÔN HỌC
    // ======================

    // Đếm sentiment theo môn học
    @Query("""
        SELECT fa.sentiment, COUNT(fa)
        FROM FeedbackAnalysis fa
        JOIN fa.feedback f
        JOIN f.classEntity c
        WHERE c.subject.id = :subjectId
        GROUP BY fa.sentiment
    """)
    List<Object[]> countSentimentBySubject(@Param("subjectId") Integer subjectId);


    // Lấy theo lớp, gom nhóm theo topic và sentiment
    @Query("""
        SELECT fa.topic, fa.sentiment, COUNT(fa)
        FROM FeedbackAnalysis fa
        WHERE fa.feedback.classEntity.id = :classId
        GROUP BY fa.topic, fa.sentiment
        ORDER BY fa.topic ASC, fa.sentiment DESC
    """)
    List<Object[]> countByTopicAndSentiment(@Param("classId") Integer classId);

    @Query("""
        SELECT fa.topic, fa.sentiment, COUNT(fa)
        FROM FeedbackAnalysis fa
        GROUP BY fa.topic, fa.sentiment
        ORDER BY fa.topic ASC, fa.sentiment DESC
    """)
    List<Object[]> countAllByTopicAndSentiment();
    @Query("""
        SELECT
            c.teacher.id,
            c.teacher.fullName,
            SUM(CASE WHEN fa.sentiment = 2 THEN 1 ELSE 0 END) AS positive,
            SUM(CASE WHEN fa.sentiment = 1 THEN 1 ELSE 0 END) AS neutral,
            SUM(CASE WHEN fa.sentiment = 0 THEN 1 ELSE 0 END) AS negative
        FROM FeedbackAnalysis fa
        JOIN fa.feedback f
        JOIN f.classEntity c
        WHERE fa.topic = 0
        GROUP BY c.teacher.id, c.teacher.fullName
        HAVING COUNT(fa) > 0
    """)
    List<Object[]> getLecturerSentimentSummary();


    @Query("""
        SELECT
            c.id,
            c.className,
            c.teacher.fullName,
            SUM(CASE WHEN fa.sentiment = 2 THEN 1 ELSE 0 END) AS positive,
            SUM(CASE WHEN fa.sentiment = 1 THEN 1 ELSE 0 END) AS neutral,
            SUM(CASE WHEN fa.sentiment = 0 THEN 1 ELSE 0 END) AS negative
        FROM FeedbackAnalysis fa
        JOIN fa.feedback f
        JOIN f.classEntity c
        GROUP BY c.id, c.className, c.teacher.fullName
        HAVING COUNT(fa) > 0
    """)
    List<Object[]> getClassSentimentSummary();

}
