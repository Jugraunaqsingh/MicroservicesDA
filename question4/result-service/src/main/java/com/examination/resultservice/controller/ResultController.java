package com.examination.resultservice.controller;

import com.examination.resultservice.model.ExamResult;
import com.examination.resultservice.service.ResultService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/results")
@CrossOrigin(origins = "*")
public class ResultController {

    @Autowired
    private ResultService resultService;

    @PostMapping("/submit")
    public CompletableFuture<ResponseEntity<ExamResult>> submitExam(
            @RequestParam Long userId,
            @RequestParam Long examId,
            @RequestBody Map<Long, String> answers) {

        return resultService.calculateResultAsync(userId, examId, answers)
                .thenApply(ResponseEntity::ok);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ExamResult>> getUserResults(@PathVariable Long userId) {
        List<ExamResult> results = resultService.getUserResults(userId);
        return ResponseEntity.ok(results);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExamResult> getResultById(@PathVariable Long id) {
        Optional<ExamResult> result = resultService.getResultById(id);
        return result.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/{id}/report")
    public CompletableFuture<ResponseEntity<Map<String, Object>>> getDetailedReport(@PathVariable Long id) {
        return resultService.generateDetailedReportAsync(id)
                .thenApply(ResponseEntity::ok);
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Result Service is healthy");
    }
}
