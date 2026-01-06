package com.example.springboot_education.services.feedback;

import com.example.springboot_education.dtos.feedback.AdminDashboardDTO;
import com.example.springboot_education.dtos.feedback.ClassFeedbackSummaryDTO;
import com.example.springboot_education.dtos.feedback.ClassRankingDTO;
import com.example.springboot_education.dtos.feedback.FeedbackListDTO;
import com.example.springboot_education.dtos.feedback.LecturerFeedbackStatsDTO;
import com.example.springboot_education.dtos.feedback.SentimentStatDTO;
import com.example.springboot_education.dtos.feedback.TopicStatDTO;
import com.example.springboot_education.entities.ClassEntity;
import com.example.springboot_education.repositories.ClassRepository;
import com.example.springboot_education.repositories.FeedbackAnalysisRepository;
import com.example.springboot_education.repositories.FeedbackRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FeedbackAnalysisService {

    private final FeedbackAnalysisRepository feedbackAnalysisRepository;
    private final FeedbackRepository feedbackRepository;
    private final ClassRepository classRepository;

    // =========================
    // GIÁO VIÊN – THỐNG KÊ THEO LỚP
    // =========================
    public ClassFeedbackSummaryDTO getFeedbackSummaryByClass(Integer classId) {

        List<SentimentStatDTO> sentimentStats =
                feedbackAnalysisRepository.countBySentimentInClass(classId)
                        .stream()
                        .map(obj -> new SentimentStatDTO(
                                (Integer) obj[0],
                                (Long) obj[1]
                        ))
                        .collect(Collectors.toList());

        List<TopicStatDTO> topicStats =
                feedbackAnalysisRepository.countByTopicInClass(classId)
                        .stream()
                        .map(obj -> new TopicStatDTO(
                                (Integer) obj[0],
                                (Long) obj[1]
                        ))
                        .collect(Collectors.toList());

        ClassFeedbackSummaryDTO dto = new ClassFeedbackSummaryDTO();
        dto.setClassId(classId);
        dto.setSentimentStats(sentimentStats);
        dto.setTopicStats(topicStats);

        return dto;
    }
    public List<FeedbackListDTO> getFeedbackList(Integer classId) {

        ClassEntity classEntity = classRepository.findById(classId)
                .orElseThrow(() -> new RuntimeException("Class not found"));

        return feedbackRepository.findByClassEntity(classEntity)
                .stream()
                .map(fb -> new FeedbackListDTO(
                        fb.getId(),
                        fb.getContent(),
                        fb.getCreatedAt()
                ))
                .collect(Collectors.toList());
    }

    // =========================
    // ADMIN – THỐNG KÊ TOÀN HỆ THỐNG
    // =========================
    public AdminDashboardDTO getAdminDashboardStats() {

        List<SentimentStatDTO> sentimentStats =
                feedbackAnalysisRepository.countSentimentSystemWide()
                        .stream()
                        .map(obj -> new SentimentStatDTO(
                                (Integer) obj[0],
                                (Long) obj[1]
                        ))
                        .collect(Collectors.toList());

        List<TopicStatDTO> topicStats =
                feedbackAnalysisRepository.countTopicSystemWide()
                        .stream()
                        .map(obj -> new TopicStatDTO(
                                (Integer) obj[0],
                                (Long) obj[1]
                        ))
                        .collect(Collectors.toList());

        AdminDashboardDTO dto = new AdminDashboardDTO();
        dto.setSentimentStats(sentimentStats);
        dto.setTopicStats(topicStats);

        return dto;
    }


    // Trả ra Map mỗi topic → list sentiment + count
    public Map<String, List<SentimentStatDTO>> getSummaryByClass(Integer classId) {

        // Map topic code → tên hiển thị
        Map<Integer, String> topicNames = Map.of(
                0, "lecturer",
                1, "facility",
                2, "training_program",
                3, "others"
        );

        Map<String, List<SentimentStatDTO>> result = new LinkedHashMap<>();

        // Khởi tạo sẵn key để trả về không bị thiếu
        topicNames.values().forEach(name -> result.put(name, new ArrayList<>()));

        var raw = feedbackAnalysisRepository.countByTopicAndSentiment(classId);

        for (Object[] row : raw) {
            Integer topic = (Integer) row[0];
            Integer sentiment = (Integer) row[1];
            Long count = (Long) row[2];

            String key = topicNames.get(topic);
            result.get(key).add(new SentimentStatDTO(sentiment, count));
        }

        return result;
    }

    public Map<String, List<SentimentStatDTO>> getSummaryAll() {

    Map<Integer, String> topicNames = Map.of(
                0, "lecturer",
                1, "facility",
                2, "training_program",
                3, "others"
    );

    Map<String, List<SentimentStatDTO>> result = new LinkedHashMap<>();
    topicNames.values().forEach(name -> result.put(name, new ArrayList<>()));

    var raw = feedbackAnalysisRepository.countAllByTopicAndSentiment();

    for (Object[] row : raw) {
        Integer topic = (Integer) row[0];
        Integer sentiment = (Integer) row[1];
        Long count = (Long) row[2];

        String key = topicNames.get(topic);
        result.get(key).add(new SentimentStatDTO(sentiment, count));
    }

    return result;
}

public Map<String, List<LecturerFeedbackStatsDTO>> getTopLecturers() {

        List<LecturerFeedbackStatsDTO> list = feedbackAnalysisRepository.getLecturerSentimentSummary()
                .stream()
                .map(r -> {
                    Integer id = (Integer) r[0];
                    String name = (String) r[1];
                    Long pos = (Long) r[2];
                    Long neu = (Long) r[3];
                    Long neg = (Long) r[4];

                    long total = pos + neu + neg;
                    double avg = (pos * 3.0 + neu * 2.0 + neg * 1.0) / total;
                    double stars = (avg / 3.0) * 5.0;

                    return new LecturerFeedbackStatsDTO(id, name, pos, neu, neg, avg, stars);
                })
                .collect(Collectors.toList());

        List<LecturerFeedbackStatsDTO> topBest = list.stream()
                .sorted(Comparator.comparingDouble(LecturerFeedbackStatsDTO::getStars).reversed())
                .limit(10)
                .collect(Collectors.toList());

        List<LecturerFeedbackStatsDTO> topWorst = list.stream()
                .sorted(Comparator.comparingDouble(LecturerFeedbackStatsDTO::getStars))
                .limit(10)
                .collect(Collectors.toList());

        return Map.of(
                "top_best", topBest,
                "top_worst", topWorst
        );
    }


    public Map<String, List<ClassRankingDTO>> getClassRanking() {

        List<ClassRankingDTO> all = feedbackAnalysisRepository.getClassSentimentSummary().stream().map(r -> {
            Integer id = (Integer) r[0];
            String name = (String) r[1];
            String teacher = (String) r[2];
            Long pos = (Long) r[3];
            Long neu = (Long) r[4];
            Long neg = (Long) r[5];

            double avgScore = (pos * 3 + neu * 2 + neg * 1) / (double)(pos + neu + neg);
            double stars = (avgScore / 3) * 5;

            return new ClassRankingDTO(id, name, teacher, pos, neu, neg, avgScore, stars);
        }).toList();

        List<ClassRankingDTO> topBest = all.stream()
                .sorted((a, b) -> Double.compare(b.getAvgScore(), a.getAvgScore()))
                .limit(10)
                .toList();

        List<ClassRankingDTO> topWorst = all.stream()
                .sorted(Comparator.comparingDouble(ClassRankingDTO::getAvgScore))
                .limit(10)
                .toList();

        return Map.of(
                "top_best", topBest,
                "top_worst", topWorst
        );
    }
}

