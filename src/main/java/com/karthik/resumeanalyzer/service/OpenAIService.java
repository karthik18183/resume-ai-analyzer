package com.karthik.resumeanalyzer.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.karthik.resumeanalyzer.model.AnalysisResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
public class OpenAIService {

    @Value("${openai.api.key}")
    private String apiKey;

    @Value("${openai.api.url:https://api.openai.com/v1/chat/completions}")
    private String apiUrl;

    @Value("${openai.model:gpt-3.5-turbo}")
    private String model;

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();

    public AnalysisResponse analyzeResume(String resumeText, String jobDescription) {
        String prompt = buildPrompt(resumeText, jobDescription);
        String rawResponse = callOpenAI(prompt);
        return parseResponse(rawResponse);
    }

    private String buildPrompt(String resumeText, String jobDescription) {
        return """
            You are an expert AI resume analyst and career coach.
            
            Analyze the following resume against the job description and return a JSON response with this exact structure:
            {
              "fitScore": <integer 0-100>,
              "summary": "<2-3 sentence honest assessment>",
              "matchedKeywords": ["keyword1", "keyword2", ...],
              "missingKeywords": ["keyword1", "keyword2", ...],
              "improvements": ["improvement1", "improvement2", "improvement3", "improvement4", "improvement5"],
              "rewrittenSummary": "<rewritten professional summary optimized for this role, 3-4 sentences>",
              "experienceLevel": "<Junior | Mid-Level | Senior>"
            }
            
            Rules:
            - fitScore: percentage match between resume and job description
            - matchedKeywords: skills/technologies that appear in BOTH resume and job description
            - missingKeywords: important skills from job description NOT in resume
            - improvements: 5 specific, actionable bullet points to improve the resume for this role
            - rewrittenSummary: a compelling professional summary tailored to the job description
            - Return ONLY valid JSON, no markdown, no extra text
            
            RESUME:
            %s
            
            JOB DESCRIPTION:
            %s
            """.formatted(resumeText, jobDescription);
    }

    private String callOpenAI(String prompt) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(apiKey);

        Map<String, Object> message = new HashMap<>();
        message.put("role", "user");
        message.put("content", prompt);

        Map<String, Object> body = new HashMap<>();
        body.put("model", model);
        body.put("messages", List.of(message));
        body.put("temperature", 0.3);
        body.put("max_tokens", 1500);

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);

        try {
            ResponseEntity<String> response = restTemplate.postForEntity(apiUrl, request, String.class);
            JsonNode root = objectMapper.readTree(response.getBody());
            return root.path("choices").get(0).path("message").path("content").asText();
        } catch (Exception e) {
            throw new RuntimeException("Failed to call OpenAI API: " + e.getMessage(), e);
        }
    }

    private AnalysisResponse parseResponse(String rawJson) {
        try {
            String cleaned = rawJson.trim()
                .replaceAll("^```json", "")
                .replaceAll("^```", "")
                .replaceAll("```$", "")
                .trim();
            return objectMapper.readValue(cleaned, AnalysisResponse.class);
        } catch (Exception e) {
            AnalysisResponse fallback = new AnalysisResponse();
            fallback.setSummary("Analysis completed. Raw response: " + rawJson);
            fallback.setFitScore(0);
            fallback.setMatchedKeywords(List.of());
            fallback.setMissingKeywords(List.of());
            fallback.setImprovements(List.of("Could not parse structured response. Please try again."));
            fallback.setRewrittenSummary("");
            fallback.setExperienceLevel("Unknown");
            return fallback;
        }
    }
}
