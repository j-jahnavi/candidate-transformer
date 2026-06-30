package com.eightfold.transformer.cli;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.eightfold.transformer.config.ConfigReader;
import com.eightfold.transformer.config.JsonWriter;
import com.eightfold.transformer.merger.CandidateMerger;
import com.eightfold.transformer.model.CandidateProfile;
import com.eightfold.transformer.parser.CsvParser;
import com.eightfold.transformer.parser.ResumeParser;
import com.eightfold.transformer.projection.ProfileProjection;
import com.eightfold.transformer.validation.ProfileValidator;

public class Application {

    public static void main(String[] args) {

        CsvParser csvParser =
                new CsvParser();

        ResumeParser resumeParser =
                new ResumeParser();

        CandidateProfile csvProfile =
                csvParser.parse(
                        "input/recruiter.csv");

        CandidateProfile resumeProfile =
                resumeParser.parse(
                        "input/resume.txt");

        CandidateMerger merger =
                new CandidateMerger();

        CandidateProfile finalProfile =
                merger.merge(
                        csvProfile,
                        resumeProfile);

        ProfileValidator validator =
                new ProfileValidator();

        if (!validator.validate(finalProfile)) {
            System.out.println("Invalid Profile");
            return;
        }

        System.out.println("\nFinal Merged Profile:");
        System.out.println(finalProfile);

        ConfigReader config =
                new ConfigReader();

        ProfileProjection projection =
                new ProfileProjection();

        System.out.println("\nProjected Output:");

        try {
            ObjectMapper mapper = new ObjectMapper();

            String projectedJson =
                    mapper.writerWithDefaultPrettyPrinter()
                            .writeValueAsString(
                                    projection.project(
                                            finalProfile,
                                            config.includeConfidence(),
                                            config.includeProvenance()));

            System.out.println(projectedJson);

        } catch (Exception e) {
            e.printStackTrace();
        }

        JsonWriter writer =
                new JsonWriter();

        writer.write(finalProfile);

        System.out.println("\nJSON written to output.json");
    }
}