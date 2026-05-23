package com.example.CognitioFlow.model;

import java.util.List;

public class AnalysisResponse {
    private int score;
    private String justification;
    private List<Evidence> evidence;
    private List<String> kpis;
    private String gaps;
    private List<String> questions;

    // Nested class for tagged evidence
    public static class Evidence {
        private String quote;
        private String sentiment; // POSITIVE, NEGATIVE, NEUTRAL

        public Evidence(String quote, String sentiment) {
            this.quote = quote;
            this.sentiment = sentiment;
        }
        // Getters and Setters
        public String getQuote() { return quote; }
        public String getSentiment() { return sentiment; }
    }

    // Getters and Setters for all fields...
    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }
    public String getJustification() { return justification; }
    public void setJustification(String justification) { this.justification = justification; }
    public List<Evidence> getEvidence() { return evidence; }
    public void setEvidence(List<Evidence> evidence) { this.evidence = evidence; }
    public List<String> getKpis() { return kpis; }
    public void setKpis(List<String> kpis) { this.kpis = kpis; }
    public String getGaps() { return gaps; }
    public void setGaps(String gaps) { this.gaps = gaps; }
    public List<String> getQuestions() { return questions; }
    public void setQuestions(List<String> questions) { this.questions = questions; }
}