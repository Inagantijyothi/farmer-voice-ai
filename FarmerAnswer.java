package com.farmervoiceai.farmervoiceai.model;

import java.util.List;

public class FarmerAnswer {

    private String answer;
    private String language;
    private boolean needsMoreInformation;
    private String followUpQuestion;
    private List<String> possibleCauses;
    private String safetyNote;

    public FarmerAnswer() {
    }

    public FarmerAnswer(
            String answer,
            String language,
            boolean needsMoreInformation,
            String followUpQuestion,
            List<String> possibleCauses,
            String safetyNote) {

        this.answer = answer;
        this.language = language;
        this.needsMoreInformation = needsMoreInformation;
        this.followUpQuestion = followUpQuestion;
        this.possibleCauses = possibleCauses;
        this.safetyNote = safetyNote;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public boolean isNeedsMoreInformation() {
        return needsMoreInformation;
    }

    public void setNeedsMoreInformation(boolean needsMoreInformation) {
        this.needsMoreInformation = needsMoreInformation;
    }

    public String getFollowUpQuestion() {
        return followUpQuestion;
    }

    public void setFollowUpQuestion(String followUpQuestion) {
        this.followUpQuestion = followUpQuestion;
    }

    public List<String> getPossibleCauses() {
        return possibleCauses;
    }

    public void setPossibleCauses(List<String> possibleCauses) {
        this.possibleCauses = possibleCauses;
    }

    public String getSafetyNote() {
        return safetyNote;
    }

    public void setSafetyNote(String safetyNote) {
        this.safetyNote = safetyNote;
    }
}