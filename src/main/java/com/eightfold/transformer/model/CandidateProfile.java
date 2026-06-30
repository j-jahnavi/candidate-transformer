package com.eightfold.transformer.model;

import com.fasterxml.jackson.annotation.JsonProperty;
//import lombok.Data;

import java.util.List;

//@Data
public class CandidateProfile {

    public String getCandidateId() {
        return candidateId;
    }

    public void setCandidateId(String candidateId) {
        this.candidateId = candidateId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public List<String> getPhones() {
        return phones;
    }

    public void setPhones(List<String> phones) {
        this.phones = phones;
    }

    public String getHeadline() {
        return headline;
    }

    public void setHeadline(String headline) {
        this.headline = headline;
    }

    public List<String> getSkills() {
        return skills;
    }

    public void setSkills(List<String> skills) {
        this.skills = skills;
    }

    public List<Experience> getExperience() {
        return experience;
    }

    public void setExperience(List<Experience> experience) {
        this.experience = experience;
    }

    public List<Education> getEducation() {
        return education;
    }

    public void setEducation(List<Education> education) {
        this.education = education;
    }

    public List<Provenance> getProvenance() {
        return provenance;
    }

    public void setProvenance(List<Provenance> provenance) {
        this.provenance = provenance;
    }

    public Double getOverallConfidence() {
        return overallConfidence;
    }

    public void setOverallConfidence(Double overallConfidence) {
        this.overallConfidence = overallConfidence;
    }

    @JsonProperty("candidate_id")
    private String candidateId;

    @JsonProperty("full_name")
    private String fullName;

    private List<String> emails;

    private List<String> phones;

    public List<String> getEmails() {
        return emails;
    }

    public void setEmails(List<String> emails) {
        this.emails = emails;
    }

    private String headline;

    private List<String> skills;

    private List<Experience> experience;

    private List<Education> education;

    private List<Provenance> provenance;

    @JsonProperty("overall_confidence")
    private Double overallConfidence;

    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder();

        sb.append("\n=====================================\n");
        sb.append("        CANDIDATE PROFILE\n");
        sb.append("=====================================\n");

        sb.append("Candidate ID       : ")
                .append(candidateId)
                .append("\n");

        sb.append("Full Name          : ")
                .append(fullName)
                .append("\n");

        sb.append("Emails             : ")
                .append(emails)
                .append("\n");

        sb.append("Phones             : ")
                .append(phones)
                .append("\n");

        sb.append("Headline           : ")
                .append(headline)
                .append("\n");

        sb.append("Skills             : ")
                .append(skills)
                .append("\n");

        sb.append("Experience         : ")
                .append(experience)
                .append("\n");

        sb.append("Education          : ")
                .append(education)
                .append("\n");

        sb.append("Provenance         : ")
                .append(provenance)
                .append("\n");

        sb.append("Overall Confidence : ")
                .append(overallConfidence)
                .append("\n");

        sb.append("=====================================\n");

        return sb.toString();
    }
}