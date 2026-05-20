package com.example.processor.controller;

import com.example.processor.factory.FormatterFactory;
import com.example.processor.model.RawLog;
import com.example.processor.service.LogService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class LogController {
    private final LogService logService;
    private final FormatterFactory formatterFactory;

    public LogController(LogService logService, FormatterFactory formatterFactory) {
        this.logService = logService;
        this.formatterFactory = formatterFactory;
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "UP");
    }

    @PostMapping("/logs")
    public ResponseEntity<Void> accept(@RequestBody RawLog rawLog) {
        logService.accept(rawLog);
        return ResponseEntity.accepted().build();
    }

    @GetMapping("/logs/raw")
    public Object rawLogs() {
        return logService.rawLogs();
    }

    @DeleteMapping("/logs")
    public ResponseEntity<Void> clearLogs() {
        logService.clearAll();
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/logs/processed")
    public Object processedLogs(@RequestParam(required = false) String category) {
        return logService.processedLogs(category);
    }

    @GetMapping("/stats")
    public Object stats() {
        return logService.stats();
    }

    @GetMapping("/format")
    public ResponseEntity<String> format(@RequestParam(defaultValue = "json") String type,
                                         @RequestParam(required = false) String category) {
        var formatter = formatterFactory.create(type);
        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(formatter.contentType()))
                .body(formatter.format(logService.processedLogs(category)));
    }

    @GetMapping("/performance")
    public Object performance() {
        return logService.benchmark();
    }
}
