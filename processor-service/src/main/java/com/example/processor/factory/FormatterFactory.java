package com.example.processor.factory;

import com.example.processor.formatter.CsvLogFormatter;
import com.example.processor.formatter.HtmlLogFormatter;
import com.example.processor.formatter.JsonLogFormatter;
import com.example.processor.formatter.LogFormatter;
import org.springframework.stereotype.Component;

@Component
public class FormatterFactory {
    public LogFormatter create(String format) {
        return switch ((format == null ? "json" : format).toLowerCase()) {
            case "csv" -> new CsvLogFormatter();
            case "html" -> new HtmlLogFormatter();
            default -> new JsonLogFormatter();
        };
    }
}
