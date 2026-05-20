package com.example.producer.controller;

import com.example.producer.service.LogProducerJob;
import com.example.producer.service.ProduceResult;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class ProducerController {
    private final LogProducerJob producerJob;

    public ProducerController(LogProducerJob producerJob) {
        this.producerJob = producerJob;
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "UP", "service", "producer-service");
    }

    @PostMapping("/produce")
    public ProduceResult produce(@RequestParam(defaultValue = "1") int count) {
        return producerJob.produceProcessableLogs(count);
    }
}
