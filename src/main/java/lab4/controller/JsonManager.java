package lab4.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lab4.model.University;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class JsonManager {
    private final ObjectMapper objectMapper = new ObjectMapper();

    public String toJson(University university) throws JsonProcessingException {
        return objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(university);
    }

    public University fromJson(String json) throws JsonProcessingException {
        return objectMapper.readValue(json, University.class);
    }

    public void writeToFile(University university, Path path) throws IOException {
        Files.writeString(path, toJson(university), StandardCharsets.UTF_8);
    }

    public University readFromFile(Path path) throws IOException {
        return fromJson(Files.readString(path, StandardCharsets.UTF_8));
    }
}
