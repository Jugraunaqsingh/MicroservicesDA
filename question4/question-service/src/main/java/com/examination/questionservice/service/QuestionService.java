package com.examination.questionservice.service;

import com.examination.questionservice.model.Question;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
public class QuestionService {

    private static final String QUESTION_SERVICE = "questionService";

    // Mock database
    private final List<Question> questions = Arrays.asList(
            new Question(1L, "What is Java?",
                    Arrays.asList("Programming Language", "Coffee", "Island", "Framework"),
                    "Programming Language", "Easy", "Java"),
            new Question(2L, "What is Spring Boot?",
                    Arrays.asList("Framework", "Library", "Tool", "Language"),
                    "Framework", "Medium", "Spring"),
            new Question(3L, "What is microservices?",
                    Arrays.asList("Architecture", "Framework", "Language", "Database"),
                    "Architecture", "Hard", "Architecture"),
            new Question(4L, "What is Circuit Breaker?",
                    Arrays.asList("Design Pattern", "Tool", "Library", "Framework"),
                    "Design Pattern", "Hard", "Design Patterns"));

    @CircuitBreaker(name = QUESTION_SERVICE, fallbackMethod = "fallbackGetAllQuestions")
    public List<Question> getAllQuestions() {
        // Simulate potential failure
        if (Math.random() > 0.7) {
            throw new RuntimeException("Question service temporarily unavailable");
        }
        return questions;
    }

    @CircuitBreaker(name = QUESTION_SERVICE, fallbackMethod = "fallbackGetQuestionById")
    public Optional<Question> getQuestionById(Long id) {
        // Simulate potential failure
        if (Math.random() > 0.8) {
            throw new RuntimeException("Question service temporarily unavailable");
        }
        return questions.stream().filter(q -> q.getId().equals(id)).findFirst();
    }

    @CircuitBreaker(name = QUESTION_SERVICE, fallbackMethod = "fallbackGetQuestionsBySubject")
    public List<Question> getQuestionsBySubject(String subject) {
        // Simulate potential failure
        if (Math.random() > 0.75) {
            throw new RuntimeException("Question service temporarily unavailable");
        }
        return questions.stream()
                .filter(q -> q.getSubject().equalsIgnoreCase(subject))
                .toList();
    }

    // Fallback methods
    public List<Question> fallbackGetAllQuestions(Exception ex) {
        return Arrays.asList(
                new Question(0L, "Service temporarily unavailable",
                        Arrays.asList("Please try again later"),
                        "Please try again later", "Info", "System"));
    }

    public Optional<Question> fallbackGetQuestionById(Long id, Exception ex) {
        return Optional.of(new Question(0L, "Service temporarily unavailable",
                Arrays.asList("Please try again later"),
                "Please try again later", "Info", "System"));
    }

    public List<Question> fallbackGetQuestionsBySubject(String subject, Exception ex) {
        return Arrays.asList(
                new Question(0L, "Service temporarily unavailable",
                        Arrays.asList("Please try again later"),
                        "Please try again later", "Info", "System"));
    }
}
