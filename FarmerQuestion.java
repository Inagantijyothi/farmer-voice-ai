package com.farmervoiceai.farmervoiceai.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class FarmerQuestion {

    @NotBlank(message = "Please provide your question")
    @Size(max = 5000, message = "Question is too long")
    private String question;

    private String language = "auto";

    public FarmerQuestion() {
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }
}