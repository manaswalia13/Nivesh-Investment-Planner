// src/main/java/com/nivesh/backend/service/RecommendationEngine.java
package com.nivesh.backend.service;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class RecommendationEngine {

    public List<String> getRecommendations(String risk, String type) {
        // Simulating Market Analysis
        if (risk.equalsIgnoreCase("High")) {
            return Arrays.asList("Reliance Industries (Large Cap)", "Tata Motors (Growth)", "Nifty 50 ETF", "Adani Green (High Risk)");
        } else if (risk.equalsIgnoreCase("Medium")) {
            return Arrays.asList("HDFC Bank (Stable)", "Infosys", "Gold BeES (ETF)", "Corporate Bonds AAA");
        } else {
            // Low Risk
            return Arrays.asList("Govt of India Bonds", "SBI Fixed Deposit", "Liquid Funds", "Sovereign Gold Bond");
        }
    }
    
    public String getMarketTrend() {
        return "Bullish (Upward Trend) - Good time to accumulate units.";
    }
}