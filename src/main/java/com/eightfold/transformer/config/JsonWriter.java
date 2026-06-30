package com.eightfold.transformer.config;

import com.eightfold.transformer.model.CandidateProfile;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;

public class JsonWriter {

    public void write(CandidateProfile profile) {

        try {

            ObjectMapper mapper =
                    new ObjectMapper();

            mapper.writerWithDefaultPrettyPrinter()
                    .writeValue(
                            new File("output.json"),
                            profile);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}