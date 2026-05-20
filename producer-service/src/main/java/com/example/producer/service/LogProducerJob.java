package com.example.producer.service;

import com.example.producer.model.BankLog;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@Component
public class LogProducerJob {
    private static final Logger log = LoggerFactory.getLogger(LogProducerJob.class);
    private final BankLogGenerator generator;
    private final RestTemplate restTemplate = new RestTemplate();
    private final String processorUrl;
    private final boolean autoProduceEnabled;

    public LogProducerJob(BankLogGenerator generator,
                          @Value("${processor.url}") String processorUrl,
                          @Value("${auto.produce.enabled:false}") boolean autoProduceEnabled) {
        this.generator = generator;
        this.processorUrl = processorUrl;
        this.autoProduceEnabled = autoProduceEnabled;
    }

    @Scheduled(fixedDelayString = "${producer.interval.ms}")
    public void sendLog() {
        if (!autoProduceEnabled) {
            return;
        }
        sendGeneratedLog(generator.generate());
    }

    public ProduceResult produceProcessableLogs(int count) {
        int safeCount = Math.max(0, Math.min(count, 5000));
        int sent = 0;
        int failed = 0;
        for (int i = 0; i < safeCount; i++) {
            boolean success = sendGeneratedLog(generator.generateProcessable());
            if (success) {
                sent++;
            } else {
                failed++;
            }
        }
        return new ProduceResult(safeCount, sent, failed);
    }

    private boolean sendGeneratedLog(BankLog bankLog) {
        try {
            ResponseEntity<Void> response = restTemplate.postForEntity(processorUrl, bankLog, Void.class);
            log.info("Log gonderildi: {} - {}", bankLog.eventType(), response.getStatusCode());
            return response.getStatusCode().is2xxSuccessful();
        } catch (RestClientException e) {
            log.warn("Processor servisine ulasilamiyor, yeniden denenecek: {}", e.getMessage());
            return false;
        }
    }
}
