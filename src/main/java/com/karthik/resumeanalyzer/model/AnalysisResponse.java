package com.karthik.resumeanalyzer.model;

import java.util.List;

public class AnalysisResponse {
    private int fitScore;
    private String summary;
    private List<String> matchedKeywords;
    private List<String> missingKeywords;
    private List<String> improvements;
    private String rewrittenSummary;
    private String experienceLevel;

    public AnalysisResponse() {}

    public int getFitScore() { return fitScore; }
    public void setFitScore(int fitScore) { this.fitScore = fitScore; }

    public String getSummary() { return summary; }
    public void setSummary(String summary) { this.summary = summary; }

    public List<String> getMatchedKeywords() { return matchedKeywords; }
    public void setMatchedKeywords(List<String> matchedKeywords) { this.matchedKeywords = matchedKeywords; }

    public List<String> getMissingKeywords() { return missingKeywords; }
    public void setMissingKeywords(List<String> missingKeywords) { this.missingKeywords = missingKeywords; }

    public List<String> getImprovements() { return improvements; }
    public void setImprovements(List<String> improvements) { this.improvements = improvements; }

    public String getRewrittenSummary() { return rewrittenSummary; }
    public void setRewrittenSummary(String rewrittenSummary) { this.rewrittenSummary = rewrittenSummary; }

    public String getExperienceLevel() { return experienceLevel; }
    public void setExperienceLevel(String experienceLevel) { this.experienceLevel = experienceLevel; }
}
