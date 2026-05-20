package com.example.processor.formatter;

import com.example.processor.model.ProcessedLog;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.util.List;

public class JsonLogFormatter implements LogFormatter {
    private final ObjectMapper mapper = new ObjectMapper()
            .registerModule(new JavaTimeModule())
            .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS)
            .enable(SerializationFeature.INDENT_OUTPUT);

    @Override
    public String format(List<ProcessedLog> logs) {
        try {
            return mapper.writeValueAsString(logs);
        } catch (JsonProcessingException e) {
            throw new IllegalStateException("JSON formatlama hatasi", e);
        }
    }

    @Override
    public String contentType() {
        return "application/json";
    }
}
