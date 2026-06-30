package com.eightfold.transformer.parser;

import com.eightfold.transformer.model.CandidateProfile;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class ResumeParser {

    public CandidateProfile parse(String path) {

        CandidateProfile profile = new CandidateProfile();

        try {

            List<String> lines =
                    Files.readAllLines(Paths.get(path));

            // Candidate name
            profile.setFullName(lines.get(0));

            List<String> skills =
                    new ArrayList<>();

            for (String line : lines) {

                if (line.contains("Java")) {
                    skills.add("Java");
                }

                if (line.contains("Spring Boot")) {
                    skills.add("Spring Boot");
                }

                if (line.contains("AWS")) {
                    skills.add("AWS");
                }
            }

            profile.setSkills(skills);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return profile;
    }
}