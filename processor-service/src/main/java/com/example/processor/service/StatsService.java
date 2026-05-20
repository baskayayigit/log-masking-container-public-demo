package com.example.processor.service;

import com.example.processor.model.StatsResponse;
import org.springframework.stereotype.Service;

@Service
public class StatsService {
    private static final long PRODUCER_TIMEOUT_MS = 10_000;

    private final LogStore logStore;

    public StatsService(LogStore logStore) {
        this.logStore = logStore;
    }

    public StatsResponse currentStats() {
        return new StatsResponse(
                logStore.totalRawCount(),
                logStore.totalProcessedCount(),
                logStore.filteredCount(),
                logStore.riskyCount(),
                producerStatus()
        );
    }

    private String producerStatus() {
        long lastSeenAt = logStore.lastProducerSeenAt();
        return lastSeenAt == 0 || System.currentTimeMillis() - lastSeenAt > PRODUCER_TIMEOUT_MS
                ? "log kaynagina ulasilamiyor"
                : "aktif";
    }
}
