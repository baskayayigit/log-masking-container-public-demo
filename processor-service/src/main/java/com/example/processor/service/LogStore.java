package com.example.processor.service;

import com.example.processor.model.ProcessedLog;
import com.example.processor.model.RawLog;
import org.springframework.stereotype.Component;

import java.util.Comparator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

@Component
public class LogStore {
    private static final int LIST_LIMIT = 5000;

    private final List<RawLog> rawLogs = new CopyOnWriteArrayList<>();
    private final List<ProcessedLog> processedLogs = new CopyOnWriteArrayList<>();
    private final AtomicLong filteredLogs = new AtomicLong();
    private volatile long lastProducerSeenAt = 0;

    public void saveRaw(RawLog rawLog) {
        lastProducerSeenAt = System.currentTimeMillis();
        rawLogs.add(rawLog);
    }

    public void saveProcessed(ProcessedLog processedLog) {
        processedLogs.add(processedLog);
    }

    public void incrementFiltered() {
        filteredLogs.incrementAndGet();
    }

    public void clear() {
        rawLogs.clear();
        processedLogs.clear();
        filteredLogs.set(0);
        lastProducerSeenAt = 0;
    }

    public List<RawLog> rawLogs() {
        return rawLogs.stream()
                .sorted(Comparator.comparing(RawLog::getTimestamp, Comparator.nullsLast(Comparator.reverseOrder())))
                .limit(LIST_LIMIT)
                .toList();
    }

    public List<ProcessedLog> processedLogs(String category) {
        return processedLogs.stream()
                .filter(log -> category == null || category.isBlank() || category.equalsIgnoreCase(log.getCategory()))
                .sorted(Comparator.comparing(ProcessedLog::getProcessedAt, Comparator.nullsLast(Comparator.reverseOrder())))
                .limit(LIST_LIMIT)
                .toList();
    }

    public long totalRawCount() {
        return rawLogs.size();
    }

    public long totalProcessedCount() {
        return processedLogs.size();
    }

    public long filteredCount() {
        return filteredLogs.get();
    }

    public long riskyCount() {
        return processedLogs.stream().filter(log -> "HIGH".equalsIgnoreCase(log.getRiskLevel())).count();
    }

    public long lastProducerSeenAt() {
        return lastProducerSeenAt;
    }
}
