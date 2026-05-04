package com.karthik.resumeanalyzer.controller;

import com.karthik.resumeanalyzer.model.AnalysisResponse;
import com.karthik.resumeanalyzer.model.ResumeRequest;
import com.karthik.resumeanalyzer.service.OpenAIService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class ResumeController {

    private final OpenAIService openAIService;

    public ResumeController(OpenAIService openAIService) {
        this.openAIService = openAIService;
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        return ResponseEntity.ok(Map.of(
            "status", "UP",
            "service", "Resume AI Analyzer",
            "version", "1.0.0"
        ));
    }

    @PostMapping("/analyze")
    public ResponseEntity<?> analyzeResume(@RequestBody ResumeRequest request) {
        if (request.getResumeText() == null || request.getResumeText().isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Resume text is required"));
        }
        if (request.getJobDescription() == null || request.getJobDescription().isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Job description is required"));
        }
        try {
            AnalysisResponse response = openAIService.analyzeResume(
                request.getResumeText(),
                request.getJobDescription()
            );
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(Map.of("error", "Analysis failed: " + e.getMessage()));
        }
    }
}
