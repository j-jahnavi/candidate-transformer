package com.eightfold.transformer.projection;

import com.eightfold.transformer.model.CandidateProfile;

import java.util.LinkedHashMap;
import java.util.Map;

public class ProfileProjection {

    public Map<String, Object> project(
            CandidateProfile profile,
            boolean includeConfidence,
            boolean includeProvenance) {

        Map<String, Object> output =
                new LinkedHashMap<>();

        output.put("full_name",
                profile.getFullName());

        output.put("emails",
                profile.getEmails());

        output.put("phones",
                profile.getPhones());

        output.put("skills",
                profile.getSkills());

        if (includeConfidence) {
            output.put(
                    "overall_confidence",
                    profile.getOverallConfidence());
        }

        if (includeProvenance) {
            output.put(
                    "provenance",
                    profile.getProvenance());
        }

        return output;
    }
}