package com.example.springboot_education.services.feedback;


import com.example.springboot_education.dtos.feedback.AiResultDTO;
import com.example.springboot_education.dtos.feedback.CreateFeedbackDTO;
import com.example.springboot_education.entities.*;
import com.example.springboot_education.repositories.*;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FeedbackService {

    private final FeedbackRepository feedbackRepository;
    private final ClassRepository classRepository;
    private final StudentRepository studentRepository;
    private final FeedbackAnalysisRepository feedbackAnalysisRepository;
    private final AiSentimentService aiSentimentService;

    public void submitFeedback(Integer userId, Integer classId, CreateFeedbackDTO dto) {

    Student student = studentRepository.findByUser_Id(userId)
            .orElseThrow(() -> new RuntimeException("Student not found"));

    ClassEntity classEntity = classRepository.findById(classId)
            .orElseThrow(() -> new RuntimeException("Class not found"));

    Feedback feedback = new Feedback();
    feedback.setContent(dto.getContent());
    feedback.setStudent(student);
    feedback.setClassEntity(classEntity);

    feedbackRepository.save(feedback);

    AiResultDTO aiResult = aiSentimentService.analyze(dto.getContent());

    FeedbackAnalysis analysis = new FeedbackAnalysis();
    analysis.setFeedback(feedback);
    analysis.setSentiment(aiResult.getSentiment());
    analysis.setTopic(aiResult.getTopic());

    feedbackAnalysisRepository.save(analysis);
}
}

