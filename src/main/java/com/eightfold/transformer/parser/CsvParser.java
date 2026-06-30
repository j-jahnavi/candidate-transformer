package com.eightfold.transformer.parser;

import com.eightfold.transformer.model.CandidateProfile;
import com.opencsv.CSVReader;

import java.io.FileReader;
import java.util.List;

public class CsvParser {

    public CandidateProfile parse(String path) {

        CandidateProfile profile = new CandidateProfile();

        try (CSVReader reader = new CSVReader(new FileReader(path))) {

            List<String[]> rows = reader.readAll();

            if (rows.size() > 1) {
                String[] data = rows.get(1);

                profile.setFullName(data[0]);
                profile.setEmails(List.of(data[1]));
                profile.setPhones(List.of(data[2]));
            }

        } catch (Exception e) {
            System.out.println("Error reading CSV: " + e.getMessage());
        }

        return profile;
    }
}