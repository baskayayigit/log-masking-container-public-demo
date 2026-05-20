package com.example.processor.formatter;

import com.example.processor.model.ProcessedLog;

import java.util.List;

public interface LogFormatter {
    String format(List<ProcessedLog> logs);
    String contentType();
}
