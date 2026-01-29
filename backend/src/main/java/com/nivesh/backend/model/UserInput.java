package com.nivesh.backend.model;

public class UserInput {
    private double savingsAmount;
    private int timePeriodYears;
    private String riskAppetite; // "High", "Medium", "Low"
    private String investmentType; // "SIP" or "LumpSum" (THIS WAS MISSING)

    // --- GETTERS AND SETTERS ---

    public double getSavingsAmount() {
        return savingsAmount;
    }

    public void setSavingsAmount(double savingsAmount) {
        this.savingsAmount = savingsAmount;
    }

    public int getTimePeriodYears() {
        return timePeriodYears;
    }

    public void setTimePeriodYears(int timePeriodYears) {
        this.timePeriodYears = timePeriodYears;
    }

    public String getRiskAppetite() {
        return riskAppetite;
    }

    public void setRiskAppetite(String riskAppetite) {
        this.riskAppetite = riskAppetite;
    }

    // --- THESE ARE THE MISSING METHODS FIXING YOUR ERROR ---
    public String getInvestmentType() {
        return investmentType;
    }

    public void setInvestmentType(String investmentType) {
        this.investmentType = investmentType;
    }
}