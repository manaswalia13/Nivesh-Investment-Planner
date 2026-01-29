package com.nivesh.backend.model;

import java.util.List;
import java.util.Map;

public class InvestmentPlan {

    // --- FINANCIAL METRICS ---
    private double totalProjectedReturn;
    private double totalMaturityValue;
    
    // --- VISUALIZATION DATA ---
    private Map<String, Double> allocationMap; // Data for Pie Chart (e.g., "Gold": 20.0)
    private List<YearlyProjection> growthGraph; // Data for Line/Area Chart

    // --- NEW: ADVISORY DATA ---
    private List<String> recommendedAssets; // Specific suggestions (e.g., "HDFC Bank")
    private String marketSentiment;         // Market Context (e.g., "Bullish")

    // --- INNER CLASS FOR GRAPH DATA ---
    public static class YearlyProjection {
        public int year;
        public double value;

        public YearlyProjection(int year, double value) {
            this.year = year;
            this.value = value;
        }
    }

    // --- GETTERS AND SETTERS ---

    public double getTotalProjectedReturn() {
        return totalProjectedReturn;
    }

    public void setTotalProjectedReturn(double totalProjectedReturn) {
        this.totalProjectedReturn = totalProjectedReturn;
    }

    public double getTotalMaturityValue() {
        return totalMaturityValue;
    }

    public void setTotalMaturityValue(double totalMaturityValue) {
        this.totalMaturityValue = totalMaturityValue;
    }

    public Map<String, Double> getAllocationMap() {
        return allocationMap;
    }

    public void setAllocationMap(Map<String, Double> allocationMap) {
        this.allocationMap = allocationMap;
    }

    public List<YearlyProjection> getGrowthGraph() {
        return growthGraph;
    }

    public void setGrowthGraph(List<YearlyProjection> growthGraph) {
        this.growthGraph = growthGraph;
    }

    public List<String> getRecommendedAssets() {
        return recommendedAssets;
    }

    public void setRecommendedAssets(List<String> recommendedAssets) {
        this.recommendedAssets = recommendedAssets;
    }

    public String getMarketSentiment() {
        return marketSentiment;
    }

    public void setMarketSentiment(String marketSentiment) {
        this.marketSentiment = marketSentiment;
    }
}