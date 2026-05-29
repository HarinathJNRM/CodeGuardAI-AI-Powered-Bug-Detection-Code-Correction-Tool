package com.harinath.aibugdetector.controller;

import com.harinath.aibugdetector.model.CodeRequest;
import com.harinath.aibugdetector.service.AIService;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin("*")
public class TestController {

    @Autowired
    private AIService aiService;

    @PostMapping("/analyze")
    public String analyzeCode(
            @RequestBody CodeRequest request
    ) {

        return aiService
                .analyzeCode(request.getCode());

    }
}