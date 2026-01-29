package com.nivesh.backend.service;

import com.nivesh.backend.model.InvestmentPlan;
import com.nivesh.backend.model.UserInput;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class InvestmentService {

    @Autowired
    private RecommendationEngine recommendationEngine; // Ensure RecommendationEngine exists!

    public InvestmentPlan calculatePlan(UserInput input) {

        // --- 1. DETERMINE ALLOCATION BASED ON RISK ---
        Map<String, Double> allocation = new HashMap<>();
        double interestRate = 0.0;
        String risk = input.getRiskAppetite() != null ? input.getRiskAppetite() : "Medium";

        switch (risk.toLowerCase()) {
            case "high":
                allocation.put("Stocks (Equity)", 70.0);
                allocation.put("Mutual Funds", 15.0);
                allocation.put("Gold", 5.0);
                allocation.put("Bonds", 10.0);
                interestRate = 0.12; // 12%
                break;
            case "medium":
                allocation.put("Stocks (Equity)", 40.0);
                allocation.put("Mutual Funds", 30.0);
                allocation.put("Gold", 10.0);
                allocation.put("FD/Bonds", 20.0);
                interestRate = 0.09; // 9%
                break;
            case "low":
            default:
                allocation.put("Stocks (Equity)", 10.0);
                allocation.put("Mutual Funds", 10.0);
                allocation.put("Gold", 20.0);
                allocation.put("FD (Fixed Deposit)", 60.0);
                interestRate = 0.06; // 6%
                break;
        }

        // --- 2. CALCULATE COMPOUND INTEREST (SIP vs LUMP SUM) ---
        List<InvestmentPlan.YearlyProjection> graphData = new ArrayList<>();
        double currentValue = 0;
        double totalInvested = 0;

        // FIXED LINE: Now has a default value "SIP"
        String type = input.getInvestmentType() != null ? input.getInvestmentType() : "SIP";

        if ("SIP".equalsIgnoreCase(type) || "Monthly".equalsIgnoreCase(type)) {
            // -- SIP CALCULATION --
            double monthlyRate = interestRate / 12;
            double monthlyInvestment = input.getSavingsAmount();

            // Year 0
            graphData.add(new InvestmentPlan.YearlyProjection(0, 0));

            for (int i = 1; i <= input.getTimePeriodYears(); i++) {
                // Compound monthly for 12 months per year
                for (int m = 0; m < 12; m++) {
                    currentValue = (currentValue + monthlyInvestment) * (1 + monthlyRate);
                    totalInvested += monthlyInvestment;
                }
                graphData.add(new InvestmentPlan.YearlyProjection(i, Math.round(currentValue)));
            }

        } else {
            // -- LUMP SUM / YEARLY CALCULATION --
            currentValue = input.getSavingsAmount();
            totalInvested = input.getSavingsAmount();

            graphData.add(new InvestmentPlan.YearlyProjection(0, currentValue));

            for (int i = 1; i <= input.getTimePeriodYears(); i++) {
                currentValue = currentValue * (1 + interestRate);
                graphData.add(new InvestmentPlan.YearlyProjection(i, Math.round(currentValue)));
            }
        }

        // --- 3. CONSTRUCT THE FINAL PLAN ---
        InvestmentPlan plan = new InvestmentPlan();

        // Set Math Results
        plan.setAllocationMap(allocation);
        plan.setGrowthGraph(graphData);
        plan.setTotalMaturityValue(Math.round(currentValue));
        plan.setTotalProjectedReturn(Math.round(currentValue - totalInvested));

        // Set Recommendations (Using the Engine)
        plan.setRecommendedAssets(recommendationEngine.getRecommendations(risk, type));
        plan.setMarketSentiment(recommendationEngine.getMarketTrend());

        return plan;
    }
}