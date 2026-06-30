package com.eightfold.transformer.merger;

import java.util.ArrayList;
import java.util.List;
import com.eightfold.transformer.model.Provenance;

import com.eightfold.transformer.confidence.ConfidenceCalculator;

import java.util.List;

import com.eightfold.transformer.model.CandidateProfile;

import com.eightfold.transformer.normalizer.PhoneNormalizer;

import java.util.List;

public class CandidateMerger {

    public CandidateProfile merge(
            CandidateProfile csv,
            CandidateProfile resume) {

        CandidateProfile result =
                new CandidateProfile();

        PhoneNormalizer normalizer =
                new PhoneNormalizer();

        if (resume.getFullName() != null) {
            result.setFullName(resume.getFullName());
        } else {
            result.setFullName(csv.getFullName());
        }

        result.setEmails(csv.getEmails());

        String normalizedPhone =
                normalizer.normalize(
                        csv.getPhones().get(0));

        result.setPhones(
                List.of(normalizedPhone));

        result.setSkills(resume.getSkills());

        ConfidenceCalculator calculator =
                new ConfidenceCalculator();

        result.setOverallConfidence(
                calculator.calculate(result));

        List<Provenance> provenance =
                new ArrayList<>();

        Provenance p1 = new Provenance();
        p1.setField("fullName");
        p1.setSource("resume.txt");
        p1.setMethod("resume parser");

        Provenance p2 = new Provenance();
        p2.setField("emails");
        p2.setSource("recruiter.csv");
        p2.setMethod("csv parser");

        provenance.add(p1);
        provenance.add(p2);

        result.setProvenance(provenance);

        return result;

    }
}