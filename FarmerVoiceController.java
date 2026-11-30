package com.farmervoiceai.farmervoiceai.controller;

import com.farmervoiceai.farmervoiceai.model.FarmerAnswer;
import com.farmervoiceai.farmervoiceai.model.FarmerQuestion;
import com.farmervoiceai.farmervoiceai.service.GeminiService;
import com.farmervoiceai.farmervoiceai.service.GeminiServiceUnavailableException;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class FarmerVoiceController {

    private final GeminiService geminiService;

    public FarmerVoiceController(GeminiService geminiService) {
        this.geminiService = geminiService;
    }

    @PostMapping("/ask")
    public FarmerAnswer askFarmer(
            @Valid @RequestBody FarmerQuestion request) {

        String language = request.getLanguage();

        if (language == null || language.isBlank()) {
            language = "auto";
        }

        String answer = geminiService.askFarmerQuestion(
                request.getQuestion(),
                language
        );

        return new FarmerAnswer(
                answer,
                language,
                false,
                null,
                List.of(),
                "This is general agricultural information, not a confirmed diagnosis."
        );
    }

    @ExceptionHandler(GeminiServiceUnavailableException.class)
    public ResponseEntity<FarmerAnswer> handleGeminiUnavailable(
            GeminiServiceUnavailableException exception) {

        FarmerAnswer answer = new FarmerAnswer(
                "Farmer Voice AI is temporarily unavailable. "
                        + "Please try asking your question again shortly.",
                "auto",
                false,
                null,
                List.of(),
                "This is general agricultural information, not a confirmed diagnosis."
        );

        return ResponseEntity
                .status(HttpStatus.SERVICE_UNAVAILABLE)
                .body(answer);
    }
}