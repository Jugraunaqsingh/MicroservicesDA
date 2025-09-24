package com.examination.resultservice.model;

import java.time.LocalDateTime;
import java.util.Map;

public class ExamResult {
    private Long id;
    private Long userId;
    private Long examId;
    private Map<Long, String> answers; // questionId -> answer
    private Integer score;
    private Integer totalQuestions;
    private String grade;
    private LocalDateTime submittedAt;
    private String status;

    public ExamResult() {
    }

    public ExamResult(Long id, Long userId, Long examId, Map<Long, String> answers,
            Integer score, Integer totalQuestions, String grade,
            LocalDateTime submittedAt, String status) {
        this.id = id;
        this.userId = userId;
        this.examId = examId;
        this.answers = answers;
        this.score = score;
        this.totalQuestions = totalQuestions;
        this.grade = grade;
        this.submittedAt = submittedAt;
        this.status = status;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getExamId() {
        return examId;
    }

    public void setExamId(Long examId) {
        this.examId = examId;
    }

    public Map<Long, String> getAnswers() {
        return answers;
    }

    public void setAnswers(Map<Long, String> answers) {
        this.answers = answers;
    }

    public Integer getScore() {
        return score;
    }

    public void setScore(Integer score) {
        this.score = score;
    }

    public Integer getTotalQuestions() {
        return totalQuestions;
    }

    public void setTotalQuestions(Integer totalQuestions) {
        this.totalQuestions = totalQuestions;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public LocalDateTime getSubmittedAt() {
        return submittedAt;
    }

    public void setSubmittedAt(LocalDateTime submittedAt) {
        this.submittedAt = submittedAt;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
