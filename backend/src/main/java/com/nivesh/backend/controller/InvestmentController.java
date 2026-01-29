package com.nivesh.backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nivesh.backend.model.InvestmentPlan;
import com.nivesh.backend.model.UserInput;
import com.nivesh.backend.service.InvestmentService;

@RestController // Makes this a REST API handler
@RequestMapping("/api/nivesh") // The base URL for this controller
@CrossOrigin(origins = "http://localhost:3000") // IMPORTANT: Allows React to talk to Java
public class InvestmentController {

    @Autowired
    private InvestmentService investmentService;

    // This creates the URL: POST http://localhost:8080/api/nivesh/calculate
    @PostMapping("/calculate")
    public InvestmentPlan getInvestmentPlan(@RequestBody UserInput input) {
        System.out.println("Received Request for Risk: " + input.getRiskAppetite());
        return investmentService.calculatePlan(input);
    }
}