package com.eightfold.transformer.confidence;

import com.eightfold.transformer.model.CandidateProfile;

public class ConfidenceCalculator {

    public double calculate(CandidateProfile profile) {

        double score = 0.0;

        if (profile.getFullName() != null)
            score += 0.30;

        if (profile.getEmails() != null)
            score += 0.20;

        if (profile.getPhones() != null)
            score += 0.20;

        if (profile.getSkills() != null)
            score += 0.30;

        return score;
    }
}