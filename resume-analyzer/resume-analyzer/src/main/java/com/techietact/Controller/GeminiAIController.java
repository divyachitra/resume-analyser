package com.techietact.Controller;

import java.util.Map;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.techietact.service.GeminiAIService;

@RestController
@RequestMapping("/api/ai")
@CrossOrigin("*")
public class GeminiAIController {

    private final GeminiAIService geminiAIService;

    public GeminiAIController(GeminiAIService geminiAIService) {
        this.geminiAIService = geminiAIService;
    }

    @PostMapping("/analyze")
    public String analyze(@RequestBody Map<String,String> body){
        return geminiAIService.analyze(body.get("prompt"));
    }


}
