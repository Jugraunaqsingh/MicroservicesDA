package com.examination.resultservice.service;

import com.examination.resultservice.model.ExamResult;
import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.CompletableFuture;

@Service
public class ResultService {

    private static final String RESULT_SERVICE = "resultService";

    // Mock database
    private final Map<Long, ExamResult> results = new HashMap<>();
    private Long nextId = 1L;

    @Bulkhead(name = RESULT_SERVICE, type = Bulkhead.Type.THREADPOOL)
    public CompletableFuture<ExamResult> calculateResultAsync(Long userId, Long examId, Map<Long, String> answers) {
        return CompletableFuture.supplyAsync(() -> {
            // Simulate processing time
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            // Calculate score (simplified)
            int score = calculateScore(answers);
            String grade = calculateGrade(score, answers.size());

            ExamResult result = new ExamResult(
                    nextId++, userId, examId, answers, score, answers.size(),
                    grade, LocalDateTime.now(), "COMPLETED");

            results.put(result.getId(), result);
            return result;
        });
    }

    @Bulkhead(name = RESULT_SERVICE, type = Bulkhead.Type.SEMAPHORE)
    public List<ExamResult> getUserResults(Long userId) {
        // Simulate database query
        return results.values().stream()
                .filter(result -> result.getUserId().equals(userId))
                .sorted((r1, r2) -> r2.getSubmittedAt().compareTo(r1.getSubmittedAt()))
                .toList();
    }

    @Bulkhead(name = RESULT_SERVICE, type = Bulkhead.Type.SEMAPHORE)
    public Optional<ExamResult> getResultById(Long id) {
        return Optional.ofNullable(results.get(id));
    }

    @Bulkhead(name = RESULT_SERVICE, type = Bulkhead.Type.THREADPOOL)
    public CompletableFuture<Map<String, Object>> generateDetailedReportAsync(Long resultId) {
        return CompletableFuture.supplyAsync(() -> {
            // Simulate report generation time
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            ExamResult result = results.get(resultId);
            if (result == null) {
                throw new RuntimeException("Result not found");
            }

            Map<String, Object> report = new HashMap<>();
            report.put("resultId", result.getId());
            report.put("userId", result.getUserId());
            report.put("score", result.getScore());
            report.put("grade", result.getGrade());
            report.put("percentage", (result.getScore() * 100.0) / result.getTotalQuestions());
            report.put("submittedAt", result.getSubmittedAt());
            report.put("status", "Report generated successfully");

            return report;
        });
    }

    private int calculateScore(Map<Long, String> answers) {
        // Mock correct answers
        Map<Long, String> correctAnswers = Map.of(
                1L, "Programming Language",
                2L, "Framework",
                3L, "Architecture",
                4L, "Design Pattern");

        return (int) answers.entrySet().stream()
                .mapToInt(entry -> correctAnswers.getOrDefault(entry.getKey(), "").equals(entry.getValue()) ? 1 : 0)
                .sum();
    }

    private String calculateGrade(int score, int total) {
        double percentage = (score * 100.0) / total;
        if (percentage >= 90)
            return "A+";
        if (percentage >= 80)
            return "A";
        if (percentage >= 70)
            return "B";
        if (percentage >= 60)
            return "C";
        if (percentage >= 50)
            return "D";
        return "F";
    }
}
