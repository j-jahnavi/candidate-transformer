package com.eightfold.transformer.config;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;

public class ConfigReader {

    public boolean includeConfidence() {

        try {
            ObjectMapper mapper =
                    new ObjectMapper();

            JsonNode node =
                    mapper.readTree(
                            new File("input/config.json"));

            return node.get(
                            "includeConfidence")
                    .asBoolean();

        } catch (Exception e) {
            return false;
        }
    }

    public boolean includeProvenance() {

        try {
            ObjectMapper mapper =
                    new ObjectMapper();

            JsonNode node =
                    mapper.readTree(
                            new File("input/config.json"));

            return node.get(
                            "includeProvenance")
                    .asBoolean();

        } catch (Exception e) {
            return false;
        }
    }
}